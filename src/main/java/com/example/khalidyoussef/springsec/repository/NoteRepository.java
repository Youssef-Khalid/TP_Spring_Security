package com.example.khalidyoussef.springsec.repository;

import com.example.khalidyoussef.springsec.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {
    public List<Note> getNotesByUsername(String username);
}
