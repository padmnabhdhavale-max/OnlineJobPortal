package com.jobportal.config;

import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.repository.JobRepository;
import com.jobportal.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final String DEMO_TAG = "[Sample/Demo Listing - Not a verified vacancy] ";
    private static final String DEMO_EMPLOYER_EMAIL = "employer@jobportal.demo";

    private final JobRepository jobRepository;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public DataInitializer(JobRepository jobRepository, UserRepository userRepository) {
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) {
        User employer = resolveSampleJobsEmployer();
        reassignDemoEmployerJobsIfNeeded(employer);

        List<SampleJob> sampleJobs = List.of(
                // IT & SOFTWARE
                new SampleJob("Java Developer", "Infosys", "Bengaluru", "₹4–7 LPA", "Full Time",
                        DEMO_TAG + "Develop and maintain enterprise Java and Spring Boot applications, REST APIs, and MySQL database integrations."),
                new SampleJob("Python Developer", "TCS", "Pune", "₹4–6 LPA", "Full Time",
                        DEMO_TAG + "Build backend automation scripts, data pipelines, and web services using Python, Django/Flask, and SQL."),
                new SampleJob("Full Stack Developer", "Tech Mahindra", "Hyderabad", "₹5–8 LPA", "Full Time",
                        DEMO_TAG + "Design responsive web interfaces and scalable Java/Spring Boot backend services with relational databases."),
                new SampleJob("Frontend Developer", "Digital Solutions", "Mumbai", "₹3–5 LPA", "Full Time",
                        DEMO_TAG + "Create clean, accessible, and responsive user interfaces using HTML5, CSS3, JavaScript, and modern UI frameworks."),
                new SampleJob("Backend Developer", "CodeWorks", "Remote", "₹4–6 LPA", "Full Time",
                        DEMO_TAG + "Architect server-side APIs, optimize SQL queries, and ensure secure authentication and reliable application performance."),
                new SampleJob("React Developer", "WebTech", "Bengaluru", "₹4–7 LPA", "Full Time",
                        DEMO_TAG + "Build modular single-page web applications with React, reusable components, state management, and REST integration."),
                new SampleJob("Software Tester", "QualityTech", "Pune", "₹3–5 LPA", "Full Time",
                        DEMO_TAG + "Execute manual and automated test cases, log defects, and verify web application quality across releases."),
                new SampleJob("Android Developer", "AppWorld", "Hyderabad", "₹4–6 LPA", "Full Time",
                        DEMO_TAG + "Develop native Android mobile apps in Kotlin/Java with clean Material UI and RESTful API integration."),

                // DATA & BUSINESS
                new SampleJob("Data Analyst", "Deloitte", "Mumbai", "₹4–7 LPA", "Full Time",
                        DEMO_TAG + "Analyze business datasets using SQL, Excel, and visualization tools to deliver actionable insights and reports."),
                new SampleJob("Business Analyst", "Accenture", "Pune", "₹4–6 LPA", "Full Time",
                        DEMO_TAG + "Gather stakeholder requirements, document functional specifications, and collaborate with engineering teams."),
                new SampleJob("Power BI Developer", "Analytics Hub", "Bengaluru", "₹4–7 LPA", "Full Time",
                        DEMO_TAG + "Design interactive Power BI dashboards, DAX calculations, and data models for executive reporting."),
                new SampleJob("Data Science Intern", "DataLabs", "Remote", "₹10K–15K/month", "Internship",
                        DEMO_TAG + "Assist in data cleaning, exploratory analysis, and introductory machine learning models using Python and pandas."),
                new SampleJob("SQL Developer", "Tech Analytics", "Chennai", "₹3–5 LPA", "Full Time",
                        DEMO_TAG + "Write optimized SQL queries, stored procedures, and database schemas while ensuring data integrity."),
                new SampleJob("MIS Executive", "Business Solutions", "Solapur", "₹2–3 LPA", "Full Time",
                        DEMO_TAG + "Prepare daily/weekly MIS reports, maintain Excel trackers, and support operations with accurate data summaries."),

                // DESIGN & MARKETING
                new SampleJob("UI/UX Designer", "Creative Studio", "Mumbai", "₹3–5 LPA", "Full Time",
                        DEMO_TAG + "Design wireframes, user flows, and intuitive web and mobile prototypes focused on great user experience."),
                new SampleJob("Graphic Designer", "Design World", "Pune", "₹2–4 LPA", "Full Time",
                        DEMO_TAG + "Create visual assets, social media creatives, branding materials, and marketing collaterals."),
                new SampleJob("Digital Marketing Executive", "MarketPro", "Bengaluru", "₹3–5 LPA", "Full Time",
                        DEMO_TAG + "Plan and execute SEO, SEM, email campaigns, and performance marketing analytics to grow online reach."),
                new SampleJob("Social Media Intern", "MediaWorks", "Remote", "₹8K–12K/month", "Internship",
                        DEMO_TAG + "Support content scheduling, community engagement, and creative campaign ideas across social platforms."),

                // INTERNSHIPS & FRESHER JOBS
                new SampleJob("Web Development Intern", "Code Academy", "Remote", "₹10K–15K/month", "Internship",
                        DEMO_TAG + "Work on HTML, CSS, JavaScript, and Java/JSP web modules alongside senior developers in an agile team."),
                new SampleJob("Java Developer Intern", "Software Labs", "Pune", "₹10K–15K/month", "Internship",
                        DEMO_TAG + "Learn and contribute to Core Java, Spring Boot, JPA, and MySQL features under mentor guidance."),
                new SampleJob("HR Intern", "Talent Solutions", "Mumbai", "₹8K–12K/month", "Internship",
                        DEMO_TAG + "Assist recruitment coordinators with candidate screening, interview scheduling, and onboarding documentation."),
                new SampleJob("Software Engineer Trainee", "NextGen Technologies", "Hyderabad", "₹3–4 LPA", "Full Time",
                        DEMO_TAG + "Entry-level software engineering role involving coding, debugging, unit testing, and product maintenance."),
                new SampleJob("Technical Support Executive", "IT Services", "Solapur", "₹2–3 LPA", "Full Time",
                        DEMO_TAG + "Troubleshoot customer technical issues, manage support tickets, and escalate complex incidents promptly."),
                new SampleJob("Python Programming Intern", "InnovateTech", "Remote", "₹10K–15K/month", "Internship",
                        DEMO_TAG + "Contribute to Python scripting, API testing, and backend utility development in a mentored environment."),
                new SampleJob("Junior Accountant", "Finance Solutions", "Pune", "₹2–3 LPA", "Full Time",
                        DEMO_TAG + "Maintain day-to-day ledgers, assist with GST/TDS reconciliation, invoicing, and monthly financial statements.")
        );

        for (SampleJob sample : sampleJobs) {
            if (!jobRepository.existsByTitleIgnoreCaseAndCompanyIgnoreCase(sample.title(), sample.company())) {
                Job job = new Job();
                job.setTitle(sample.title());
                job.setCompany(sample.company());
                job.setLocation(sample.location());
                job.setSalary(sample.salary());
                job.setJobType(sample.jobType());
                job.setDescription(sample.description());
                job.setEmployer(employer);
                jobRepository.save(job);
            }
        }
    }

    private User resolveSampleJobsEmployer() {
        return userRepository.findFirstByRoleAndEmailNotOrderByIdAsc("EMPLOYER", DEMO_EMPLOYER_EMAIL)
                .orElseGet(this::ensureSampleEmployer);
    }

    private void reassignDemoEmployerJobsIfNeeded(User targetEmployer) {
        if (DEMO_EMPLOYER_EMAIL.equalsIgnoreCase(targetEmployer.getEmail())) {
            return;
        }
        List<Job> demoOwnedJobs = jobRepository.findByEmployerEmail(DEMO_EMPLOYER_EMAIL);
        if (demoOwnedJobs.isEmpty()) {
            return;
        }
        for (Job job : demoOwnedJobs) {
            job.setEmployer(targetEmployer);
        }
        jobRepository.saveAll(demoOwnedJobs);
    }

    private User ensureSampleEmployer() {
        return userRepository.findByEmail(DEMO_EMPLOYER_EMAIL)
                .orElseGet(() -> {
                    User demoEmployer = new User();
                    demoEmployer.setName("Sample Employer");
                    demoEmployer.setEmail(DEMO_EMPLOYER_EMAIL);
                    demoEmployer.setPassword(passwordEncoder.encode("DemoEmployer@123"));
                    demoEmployer.setRole("EMPLOYER");
                    return userRepository.save(demoEmployer);
                });
    }

    private record SampleJob(
            String title,
            String company,
            String location,
            String salary,
            String jobType,
            String description
    ) {
    }
}
