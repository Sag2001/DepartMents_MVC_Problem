package com.Assigenment1.BeamAndDI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//This is the First HomeWork Problem
//This is a CakeFactory Which decides cake is made from either chocolate or strawberry.
@SpringBootApplication
public class BeamAndDiApplication implements CommandLineRunner {

    public static void main (String[] args) {
        SpringApplication.run(BeamAndDiApplication.class, args);
	}

    @Override
    public void run(String... args) {

    }

}
