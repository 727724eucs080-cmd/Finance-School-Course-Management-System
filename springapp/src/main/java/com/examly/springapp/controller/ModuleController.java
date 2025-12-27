package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Module;
import com.examly.springapp.repository.ModuleRepo;

@RestController
@RequestMapping("/api/modules")
public class ModuleController {

    @Autowired
    private ModuleRepo moduleRepo;

    @PostMapping
    public ResponseEntity<Module> addModule(@RequestBody Module module) {
        Module saved = moduleRepo.save(module);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Module>> getAllModules() {
        List<Module> modules = moduleRepo.findAll();
        return new ResponseEntity<>(modules, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Module> getModuleById(@PathVariable Long id) {
        Module module = moduleRepo.findById(id).orElse(null);
        return new ResponseEntity<>(module, HttpStatus.OK);
    }
}
