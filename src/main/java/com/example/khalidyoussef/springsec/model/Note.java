package com.example.khalidyoussef.springsec.model;

import jakarta.persistence.*;

@Table(name="notes")
public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String username;
    String matiere;
    int note;
}