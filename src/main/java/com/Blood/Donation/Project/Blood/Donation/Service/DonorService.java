package com.Blood.Donation.Project.Blood.Donation.Service;

import com.Blood.Donation.Project.Blood.Donation.Entity.Blood;
import com.Blood.Donation.Project.Blood.Donation.Entity.Donor;
import com.Blood.Donation.Project.Blood.Donation.Repository.DonorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonorService {

    @Autowired
    DonorRepository donorRepository;

    public List<Donor> getdonor()
    {
        return donorRepository.findAll();
    }

    public Donor insertdonor(Donor donor)
    {
        return donorRepository.save(donor);
    }

    public Donor updatedonor(long dId, Donor donor1)
    {
        Donor donor2=donorRepository.findById(dId).orElse(null);
        donor2.setBlood_status(donor1.getBlood_status());
        donor2.setDbloodgroup(donor1.getDbloodgroup());
        donor2.setDname(donor1.getDname());
        donor2.setMedical(donor1.getMedical());
        donor2.setDphoneno(donor1.getDphoneno());
        return donorRepository.save(donor2);
    }

    public Donor deletedonor(long dId)
    {
        Donor donor3=donorRepository.findById(dId).orElse(null);
        if (donor3 != null)
        {
            donorRepository.delete(donor3);
        }
        return donor3;
    }


}
