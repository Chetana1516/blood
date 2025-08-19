package com.Blood.Donation.Project.Blood.Donation.Controller;

import com.Blood.Donation.Project.Blood.Donation.Entity.Patient;
import com.Blood.Donation.Project.Blood.Donation.Entity.SOS;
import com.Blood.Donation.Project.Blood.Donation.Service.SosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sos")
public class SosController {

    @Autowired
    SosService sosService;

    @GetMapping
    public ResponseEntity<List<SOS>> getsos()
    {
        return ResponseEntity.ok(sosService.getsos());
    }

    @PostMapping
    public ResponseEntity<SOS> insertsos(@RequestBody SOS sos)
    {
        return ResponseEntity.ok(sosService.insertsos(sos));
    }
}
