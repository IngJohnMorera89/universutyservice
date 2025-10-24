package com.devsenior.jmorera.universutyservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.jmorera.universutyservice.model.Program;
import com.devsenior.jmorera.universutyservice.service.ProgramService;

@RestController
@RequestMapping("/api/promam")
public class ProgramController {

    private final ProgramService programService;

    public ProgramController(ProgramService programService){
        this.programService=programService;
    }

    @GetMapping("faculty/{code}")
    public List<Program> getByCode(@PathVariable Long code){
        return programService.getAllByFaculty(code);
    }



}
