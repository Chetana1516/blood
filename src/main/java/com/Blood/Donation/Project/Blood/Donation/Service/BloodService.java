package com.Blood.Donation.Project.Blood.Donation.Service;

import com.Blood.Donation.Project.Blood.Donation.Entity.Blood;
import com.Blood.Donation.Project.Blood.Donation.Repository.BloodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BloodService {
    
    @Autowired
    BloodRepository bloodRepository;

    public List<Blood> getblood()
    {
        return bloodRepository.findAll();
    }

    public Blood insertblood(Blood blood)
    {
        return bloodRepository.save(blood);
    }

    public Blood updateblood(long bId, Blood blood1)
    {
        Blood blood2=bloodRepository.findById(bId).orElse(null);
        blood2.setHospital(blood1.getHospital());
        blood2.setDonor(blood1.getDonor());
        blood2.setMedical(blood1.getMedical());
        return bloodRepository.save(blood2);
    }

    public Blood deleteblood(long bId)
    {
        Blood blood3=bloodRepository.findById(bId).orElse(null);
        if (blood3 != null)
        {
            bloodRepository.delete(blood3);
        }
        return blood3;
    }
}
