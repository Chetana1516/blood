package com.Blood.Donation.Project.Blood.Donation.Controller;

import com.Blood.Donation.Project.Blood.Donation.Entity.Medical;
import com.Blood.Donation.Project.Blood.Donation.Entity.Patient;
import com.Blood.Donation.Project.Blood.Donation.Service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    PatientService patientService;

    @GetMapping
    public ResponseEntity<List<Patient>> getpatient()
    {
        return ResponseEntity.ok(patientService.getpatient());
    }

    @PostMapping
    public ResponseEntity<Patient> insertpatient(@RequestBody Patient patient)
    {
        return ResponseEntity.ok(patientService.insertpatient(patient));
    }

    @PutMapping("{p_id}")
    public ResponseEntity<Patient> updatepatient(@PathVariable long p_id, @RequestBody Patient patient1)
    {
        return ResponseEntity.ok(patientService.updatepatient(p_id,patient1));
    }

    @DeleteMapping("{p_id}")
    public ResponseEntity<Patient> deletepatient(@PathVariable long p_id)
    {
        return ResponseEntity.ok(patientService.deletepatient(p_id));
    }
}
