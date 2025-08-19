package com.Blood.Donation.Project.Blood.Donation.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor @NoArgsConstructor

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long u_id;
    private String u_name;
    private long u_phoneno;
    private String u_bloodgroup;
    private String password;

    @ManyToOne
    private Admin admin;

}
