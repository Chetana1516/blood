package com.Blood.Donation.Project.Blood.Donation.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor @NoArgsConstructor

@Data

@Entity
public class Donor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long d_id;
    private String dname;
    private String dbloodgroup;
    private long dphoneno;
    private String blood_status;

    @OneToOne
    @JoinColumn(name = "medical_id")
    private Medical medical;
}
