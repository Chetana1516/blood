package com.Blood.Donation.Project.Blood.Donation.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Scanner;

@AllArgsConstructor @NoArgsConstructor
@Data

@Entity
public class SOS {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long n_id;

   // @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    //@EmbeddedId
    private long s_id;
    private String msg;
    private String date;
    @ManyToOne
    private Admin admin;
    @ManyToOne
    private Hospital hospital;
    @ManyToOne
    private Donor donor;
    @ManyToOne
    private Patient patient;


}
