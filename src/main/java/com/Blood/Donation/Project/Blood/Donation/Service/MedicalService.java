package com.Blood.Donation.Project.Blood.Donation.Service;

import com.Blood.Donation.Project.Blood.Donation.Entity.Hospital;
import com.Blood.Donation.Project.Blood.Donation.Entity.Medical;
import com.Blood.Donation.Project.Blood.Donation.Repository.MedicalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class MedicalService {

    @Autowired
    MedicalRepository medicalRepository;

    public List<Medical> gethospital()
    {
        return medicalRepository.findAll();
    }

    public Medical insertmedical(Medical medical)
    {
        return medicalRepository.save(medical);
    }

    public Medical updatemedical(long mId, Medical medical1)
    {
       Medical medical2=medicalRepository.findById(mId).orElse(null);
       medical2.setM_date(medical1.getM_date());
       medical2.setBlood_check(medical1.getBlood_check());
       medical2.setM_location(medical1.getM_location());
      return medicalRepository.save(medical2);
    }

    public Medical deletemedical(long mId)
    {
        Medical medical3=medicalRepository.findById(mId).orElse(null);
        if (medical3 != null)
        {
            medicalRepository.delete(medical3);
        }
        return medical3;
    }
}
