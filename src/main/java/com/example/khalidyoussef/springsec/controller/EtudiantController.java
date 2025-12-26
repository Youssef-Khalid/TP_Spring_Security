package com.example.khalidyoussef.springsec.controller;

import com.example.khalidyoussef.springsec.model.Etudiant;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EtudiantController {
    @GetMapping("/liste")
    public List<Etudiant>getEtudiants(){
        return List.of(
                new Etudiant(1,"Lamrani","Yousra"),
                new Etudiant(2,"kessou","Abdo"),
                new Etudiant(3,"chadli","Adam")
        );
    }
    @GetMapping("/msg")
    public String getMessage(){
        return "Utilistaurs";
    }
}
