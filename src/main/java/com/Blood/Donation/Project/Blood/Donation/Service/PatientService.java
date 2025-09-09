package com.Blood.Donation.Project.Blood.Donation.Service;

import com.Blood.Donation.Project.Blood.Donation.Entity.Medical;
import com.Blood.Donation.Project.Blood.Donation.Entity.Patient;
import com.Blood.Donation.Project.Blood.Donation.Repository.DonorRepository;
import com.Blood.Donation.Project.Blood.Donation.Repository.MedicalRepository;
import com.Blood.Donation.Project.Blood.Donation.Repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    PatientRepository patientRepository;

@Autowired
    MedicalRepository medicalRepository;
@Autowired
    DonorRepository donorRepository;

    public List<Patient> getpatient()
    {
        return patientRepository.findAll();
    }

    public Patient insertpatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public Patient updatepatient(long pId, Patient patient1)
    {
       Patient patient2= patientRepository.findById(pId).orElse(null);
       patient2.setDonor(patient1.getDonor());
      // patient2.setP_id(patient1.getP_id());
       return patientRepository.save(patient2);
    }

    public Patient deletepatient(long pId)
    {
        Patient patient3= patientRepository.findById(pId).orElse(null);
        if (patient3 != null)
        {
            patientRepository.delete(patient3);
        }
        return patient3;
    }
}
