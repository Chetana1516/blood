package com.Blood.Donation.Project.Blood.Donation.Service;

import com.Blood.Donation.Project.Blood.Donation.Entity.Patient;
import com.Blood.Donation.Project.Blood.Donation.Entity.SOS;
import com.Blood.Donation.Project.Blood.Donation.Repository.SosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class SosService {
    @Autowired
    SosRepository sosRepository;

    public List<SOS> getsos()
    {
        return sosRepository.findAll();
    }

    public SOS insertsos(SOS sos)
    {
        return sosRepository.save(sos);
    }
}
