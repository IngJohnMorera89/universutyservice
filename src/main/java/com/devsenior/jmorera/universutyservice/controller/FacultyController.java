package com.devsenior.jmorera.universutyservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.jmorera.universutyservice.service.FacultyService;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping ("/api/faculties")

public class FacultyController {

    private final FacultyService service;

    public FacultyController(FacultyService service){
        this.service = service;
    }

    @GetMapping("/{code}")
    public Faculty getByCode(@PathVariable Long code){
        return service.getByCode(code);
    }





}
