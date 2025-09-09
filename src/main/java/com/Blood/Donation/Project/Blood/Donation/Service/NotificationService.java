package com.Blood.Donation.Project.Blood.Donation.Service;

import com.Blood.Donation.Project.Blood.Donation.Entity.Medical;
import com.Blood.Donation.Project.Blood.Donation.Entity.User;
import com.Blood.Donation.Project.Blood.Donation.Repository.MedicalRepository;
import com.Blood.Donation.Project.Blood.Donation.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;


@Service
public class NotificationService {

    @Autowired
    private MedicalRepository medicalRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private EmailNotification3daysService emailNotification3daysService;
    private List<String> sentEmailLogs;

    // Runs every day at 9 AM
    @Scheduled(cron = "0 39 6 * * ?")

    public void sendCampReminders() {
        LocalDate targetDate = LocalDate.now().plusDays(3);
        LocalDateTime startOfDay = targetDate.atStartOfDay();
        LocalDateTime endOfDay = targetDate.atTime(23, 59, 59);

        List<Medical> upcomingCamps = medicalRepository.findByDateBetween(startOfDay, endOfDay);

        for (Medical camp : upcomingCamps) {
            System.out.println("Reminder: Medical camp on " + camp.getDate() + " at " + camp.getM_location());

            List<User> users = userRepository.findAllByAdmin_AdminId(camp.getAdmin().getAdminId());

            for (User user : users) {
                String email = user.getEmail();
                if (email == null || email.trim().isEmpty()) {
                    System.out.println("Email missing for user: " + user.getU_name());
                    continue;
                }

                try {
                    emailNotification3daysService.SendEmail(
                            email,
                            "Medical Camp Reminder",
                            "Hi " + user.getU_name() + ",\n\n" +
                                    "Reminder: A medical camp is scheduled on " + camp.getDate() +
                                    " at " + camp.getM_location() + ".\n\nDonate blood and Stay healthy ❤️"
                    );
                    System.out.println("Email sent to: " + email);
                } catch (Exception e) {
                    System.out.println("Failed to send email to: " + email + " | Error: " + e.getMessage());
                }
            }
        }
    }



}
