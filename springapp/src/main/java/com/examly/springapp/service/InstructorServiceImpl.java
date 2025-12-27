package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.repository.InstructorRepo;

@Service
public class InstructorServiceImpl implements InstructorService {

    @Autowired
    private InstructorRepo instructorRepo;

    @Override
    public Instructor addInstructor(Instructor instructor) {
        return instructorRepo.save(instructor);
    }

    @Override
    public List<Instructor> getAllInstructors() {
        return instructorRepo.findAll();
    }

    @Override
    public Instructor getInstructorById(Long id) {
        return instructorRepo.findById(id).orElse(null);
    }

    @Override
    public Instructor updateInstructor(Long id, Instructor instructorDetails) {
        Instructor instructor = instructorRepo.findById(id).orElse(null);
        if (instructor != null) {
            instructor.setInstructorName(instructorDetails.getInstructorName());
            return instructorRepo.save(instructor);
        }
        return null;
    }

    @Override
    public boolean deleteInstructor(Long id) {
        if (instructorRepo.existsById(id)) {
            instructorRepo.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public Page<Instructor> getInstructorWithPagination(int page, int size) {
        return instructorRepo.findAll(
                PageRequest.of(page, size, Sort.by("instructorId")));
    }

    @Override
    public List<Instructor> getInstructorBySpecialization(String specialization) {
        return instructorRepo.findBySpecialization(specialization);
    }
}
