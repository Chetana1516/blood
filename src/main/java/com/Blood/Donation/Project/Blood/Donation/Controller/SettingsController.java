package com.Blood.Donation.Project.Blood.Donation.Controller;

import com.Blood.Donation.Project.Blood.Donation.Service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/settings")
public class SettingsController {

    @Autowired
    private NotificationService notificationService;

    @GetMapping
    public Map<String, Object> getSettings() {
        return notificationService.getSettings();
    }

    @PostMapping("/update")
    public String updateSettings(@RequestParam int days,
                                 @RequestParam int hour,
                                 @RequestParam int minute) {
        notificationService.updateSettings(days, hour, minute);
        return "✅ Settings updated successfully!";
    }
}
