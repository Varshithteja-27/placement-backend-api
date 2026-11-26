package com.hackathon.placementtrackerapi.config;

import com.hackathon.placementtrackerapi.model.Opportunity;
import com.hackathon.placementtrackerapi.model.Role;
import com.hackathon.placementtrackerapi.model.User;
import com.hackathon.placementtrackerapi.repository.OpportunityRepository;
import com.hackathon.placementtrackerapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final OpportunityRepository opportunityRepository;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            userRepository.save(User.builder()
                    .name("Aarav Sharma")
                    .email("aarav@placemate.demo")
                    .passwordHash("demo123")
                    .role(Role.STUDENT)
                    .skillsCsv("HTML, CSS, JavaScript, Git, Manual Testing")
                    .build());

            userRepository.save(User.builder()
                    .name("Priya Recruiter")
                    .email("recruiter@placemate.demo")
                    .passwordHash("demo123")
                    .role(Role.RECRUITER)
                    .skillsCsv("")
                    .build());
        }

        if (opportunityRepository.count() == 0) {
            opportunityRepository.saveAll(List.of(
                    Opportunity.builder()
                            .title("Frontend Developer Intern")
                            .companyName("PixelCraft Studio")
                            .opportunityType("INTERNSHIP")
                            .compensationText("₹18,000 / month")
                            .requiredSkillsCsv("HTML, CSS, JavaScript, Git, React, TypeScript")
                            .postedById(2L)
                            .build(),
                    Opportunity.builder()
                            .title("UI/UX Design Intern")
                            .companyName("Form & Field Design")
                            .opportunityType("INTERNSHIP")
                            .compensationText("₹15,000 / month")
                            .requiredSkillsCsv("HTML, CSS, Figma, Wireframing, Prototyping")
                            .postedById(2L)
                            .build(),
                    Opportunity.builder()
                            .title("QA Automation Engineer")
                            .companyName("Verity Loop")
                            .opportunityType("PLACEMENT")
                            .compensationText("5.5 LPA")
                            .requiredSkillsCsv("JavaScript, Manual Testing, Selenium, Java, SQL")
                            .postedById(2L)
                            .build(),
                    Opportunity.builder()
                            .title("Java Backend Developer")
                            .companyName("CloudScale Systems")
                            .opportunityType("PLACEMENT")
                            .compensationText("7.0 LPA")
                            .requiredSkillsCsv("Java, Spring Boot, MySQL, REST APIs, Git")
                            .postedById(2L)
                            .build(),
                    Opportunity.builder()
                            .title("Full Stack Web Intern")
                            .companyName("NexaLabs")
                            .opportunityType("INTERNSHIP")
                            .compensationText("₹20,000 / month")
                            .requiredSkillsCsv("HTML, CSS, JavaScript, React, Spring Boot, MySQL")
                            .postedById(2L)
                            .build(),
                    Opportunity.builder()
                            .title("Software Engineer Trainee")
                            .companyName("BrightBridge Tech")
                            .opportunityType("PLACEMENT")
                            .compensationText("6.0 LPA")
                            .requiredSkillsCsv("Java, SQL, Git, Data Structures, OOP")
                            .postedById(2L)
                            .build()
            ));
        }
    }
}