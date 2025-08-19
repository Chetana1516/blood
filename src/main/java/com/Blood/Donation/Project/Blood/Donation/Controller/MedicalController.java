package com.Blood.Donation.Project.Blood.Donation.Controller;

import com.Blood.Donation.Project.Blood.Donation.Entity.Hospital;
import com.Blood.Donation.Project.Blood.Donation.Entity.Medical;
import com.Blood.Donation.Project.Blood.Donation.Service.HospitalService;
import com.Blood.Donation.Project.Blood.Donation.Service.MedicalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medical")
public class MedicalController {
    @Autowired
    MedicalService medicalService;

    @GetMapping
    public ResponseEntity<List<Medical>> getmedical()
    {
        return ResponseEntity.ok(medicalService.gethospital());
    }

    @PostMapping
    public ResponseEntity<Medical> insertmedical(@RequestBody Medical medical)
    {
        return ResponseEntity.ok(medicalService.insertmedical(medical));
    }

    @PutMapping("{m_id}")
    public ResponseEntity<Medical> updatemedical(@PathVariable long m_id, @RequestBody Medical medical1)
    {
        return ResponseEntity.ok(medicalService.updatemedical(m_id,medical1));
    }

    @DeleteMapping("{m_id}")
    public ResponseEntity<Medical> deletemedical(@PathVariable long m_id)
    {
        return ResponseEntity.ok(medicalService.deletemedical(m_id));
    }



}
