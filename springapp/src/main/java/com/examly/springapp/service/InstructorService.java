package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Instructor;

public interface InstructorService {

    Instructor addInstructor(Instructor instructor);

    List<Instructor> getAllInstructors();

    Instructor getInstructorById(Long id);

    Instructor updateInstructor(Long id, Instructor instructor);

    boolean deleteInstructor(Long id);

    Page<Instructor> getInstructorWithPagination(int page, int size);

    List<Instructor> getInstructorBySpecialization(String specialization);
}
