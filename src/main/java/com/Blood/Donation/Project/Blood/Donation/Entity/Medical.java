package com.Blood.Donation.Project.Blood.Donation.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor @AllArgsConstructor
@Data

@Entity
public class Medical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long m_id;
    private String m_date;
    private String m_location;
    private String blood_check;

    @ManyToOne
    private Admin admin1;


}
