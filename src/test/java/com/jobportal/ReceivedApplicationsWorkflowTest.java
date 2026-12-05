package com.jobportal;

import com.jobportal.entity.Job;
import com.jobportal.entity.JobApplication;
import com.jobportal.entity.User;
import com.jobportal.repository.JobApplicationRepository;
import com.jobportal.repository.JobRepository;
import com.jobportal.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
class ReceivedApplicationsWorkflowTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private JobApplicationRepository applicationRepository;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    @SuppressWarnings("unchecked")
    void fullWorkflow_employerPostsJob_seekerApplies_employerSeesAndUpdatesApplication_isolatedFromOtherEmployers() throws Exception {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        String employerAEmail = "emp-a-" + suffix + "@test.local";
        String employerBEmail = "emp-b-" + suffix + "@test.local";
        String seekerEmail = "seeker-" + suffix + "@test.local";
        String jobTitle = "Test Role " + suffix;
        String companyName = "Test Company " + suffix;

        User employerA = null;
        User employerB = null;
        User seeker = null;
        Job postedJob = null;
        JobApplication savedApplication = null;

        try {
            // 1. Register Employer A, Employer B, and Job Seeker
            mockMvc.perform(post("/register")
                            .param("name", "Employer Alpha")
                            .param("email", employerAEmail)
                            .param("password", "Pass@123")
                            .param("role", "EMPLOYER"))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrl("/login?registered"));

            mockMvc.perform(post("/register")
                            .param("name", "Employer Beta")
                            .param("email", employerBEmail)
                            .param("password", "Pass@123")
                            .param("role", "EMPLOYER"))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrl("/login?registered"));

            mockMvc.perform(post("/register")
                            .param("name", "Job Seeker One")
                            .param("email", seekerEmail)
                            .param("password", "Pass@123")
                            .param("role", "JOB_SEEKER"))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrl("/login?registered"));

            employerA = userRepository.findByEmail(employerAEmail).orElseThrow();
            employerB = userRepository.findByEmail(employerBEmail).orElseThrow();
            seeker = userRepository.findByEmail(seekerEmail).orElseThrow();

            // 2. Login as Employer A
            MockHttpSession employerASession = new MockHttpSession();
            mockMvc.perform(post("/login")
                            .session(employerASession)
                            .param("email", employerAEmail)
                            .param("password", "Pass@123"))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrl("/dashboard"));

            // 3. Employer A posts a job
            mockMvc.perform(post("/jobs/save")
                            .session(employerASession)
                            .param("title", jobTitle)
                            .param("company", companyName)
                            .param("location", "Pune")
                            .param("salary", "5 LPA")
                            .param("jobType", "Full Time")
                            .param("description", "Workflow test job posting"))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrl("/jobs"));

            List<Job> employerAJobs = jobRepository.findByEmployerIdOrderByPostedAtDesc(employerA.getId());
            assertEquals(1, employerAJobs.size());
            postedJob = employerAJobs.get(0);
            assertEquals(jobTitle, postedJob.getTitle());
            assertEquals(employerA.getId(), postedJob.getEmployer().getId());

            // 4. Logout Employer A
            mockMvc.perform(get("/logout").session(employerASession))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrl("/login"));

            // 5. Login as Job Seeker
            MockHttpSession seekerSession = new MockHttpSession();
            mockMvc.perform(post("/login")
                            .session(seekerSession)
                            .param("email", seekerEmail)
                            .param("password", "Pass@123"))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrl("/dashboard"));

            // 6. Apply for the posted job
            mockMvc.perform(post("/apply/" + postedJob.getId())
                            .session(seekerSession))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrl("/my-applications"));

            List<JobApplication> seekerApps = applicationRepository.findApplicationsForApplicant(seeker.getId());
            assertEquals(1, seekerApps.size());
            savedApplication = seekerApps.get(0);
            assertEquals(postedJob.getId(), savedApplication.getJob().getId());
            assertEquals(seeker.getId(), savedApplication.getApplicant().getId());
            assertEquals("Pending", savedApplication.getStatus());

            // 7. Logout Job Seeker
            mockMvc.perform(get("/logout").session(seekerSession))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrl("/login"));

            // 8. Login again using the same Employer A account
            MockHttpSession employerASecondSession = new MockHttpSession();
            mockMvc.perform(post("/login")
                            .session(employerASecondSession)
                            .param("email", employerAEmail)
                            .param("password", "Pass@123"))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrl("/dashboard"));

            // 9. Open Received Applications and confirm applicant appears
            MvcResult receivedResult = mockMvc.perform(get("/received-applications")
                            .session(employerASecondSession))
                    .andExpect(status().isOk())
                    .andExpect(view().name("applicants"))
                    .andExpect(model().attributeExists("applications"))
                    .andReturn();

            List<JobApplication> receivedApps =
                    (List<JobApplication>) receivedResult.getModelAndView().getModel().get("applications");
            assertEquals(1, receivedApps.size());
            JobApplication received = receivedApps.get(0);
            assertEquals(jobTitle, received.getJob().getTitle());
            assertEquals(companyName, received.getJob().getCompany());
            assertEquals("Job Seeker One", received.getApplicant().getName());
            assertEquals(seekerEmail, received.getApplicant().getEmail());
            assertNotNull(received.getAppliedAt());
            assertEquals("Pending", received.getStatus());

            // 10. Employer B must NOT see Employer A's applications or modify them
            MockHttpSession employerBSession = new MockHttpSession();
            mockMvc.perform(post("/login")
                            .session(employerBSession)
                            .param("email", employerBEmail)
                            .param("password", "Pass@123"))
                    .andExpect(status().is3xxRedirection());

            MvcResult employerBResult = mockMvc.perform(get("/received-applications")
                            .session(employerBSession))
                    .andExpect(status().isOk())
                    .andExpect(view().name("applicants"))
                    .andReturn();

            List<JobApplication> employerBApps =
                    (List<JobApplication>) employerBResult.getModelAndView().getModel().get("applications");
            assertTrue(employerBApps.isEmpty(), "Employer B should not see Employer A's applicants");

            mockMvc.perform(post("/application/update/" + savedApplication.getId())
                            .session(employerBSession)
                            .param("status", "Accepted"))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrl("/received-applications"));

            assertEquals("Pending",
                    applicationRepository.findById(savedApplication.getId()).orElseThrow().getStatus());

            // 11. Employer A can Accept and Reject the application
            mockMvc.perform(post("/application/update/" + savedApplication.getId())
                            .session(employerASecondSession)
                            .param("status", "Accepted"))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrl("/received-applications"));
            assertEquals("Accepted",
                    applicationRepository.findById(savedApplication.getId()).orElseThrow().getStatus());

            mockMvc.perform(post("/application/update/" + savedApplication.getId())
                            .session(employerASecondSession)
                            .param("status", "Rejected"))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrl("/received-applications"));
            assertEquals("Rejected",
                    applicationRepository.findById(savedApplication.getId()).orElseThrow().getStatus());
        } finally {
            if (savedApplication != null && savedApplication.getId() != null) {
                applicationRepository.deleteById(savedApplication.getId());
            }
            if (postedJob != null && postedJob.getId() != null) {
                jobRepository.deleteById(postedJob.getId());
            }
            if (employerA != null && employerA.getId() != null) {
                userRepository.deleteById(employerA.getId());
            }
            if (employerB != null && employerB.getId() != null) {
                userRepository.deleteById(employerB.getId());
            }
            if (seeker != null && seeker.getId() != null) {
                userRepository.deleteById(seeker.getId());
            }
        }
    }
}
