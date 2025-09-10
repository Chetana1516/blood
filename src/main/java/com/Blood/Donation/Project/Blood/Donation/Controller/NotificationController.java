package com.Blood.Donation.Project.Blood.Donation.Controller;

import com.Blood.Donation.Project.Blood.Donation.Service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/notifications")
@CrossOrigin(origins = "*")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping
    public List<Map<String, Object>> getLogs() {
        return notificationService.getSentEmailLogs();
    }
}
