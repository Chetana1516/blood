package com.Blood.Donation.Project.Blood.Donation.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor @NoArgsConstructor
@Data

@Entity
public class Blood {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long b_id;

    @ManyToOne
    private Hospital hospital;

    @ManyToOne
    private Donor donor;

    @ManyToOne
    private Medical medical;

}