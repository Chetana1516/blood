package com.Blood.Donation.Project.Blood.Donation;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling //without this notification wont work daily
  public class BloodDonationApplication {

	public static void main(String[] args)  {
		SpringApplication.run(BloodDonationApplication.class, args);

	}


}
