package com.example.demoBackend.controller;

import com.example.demoBackend.dto.DemoResponseDTO;
import com.example.demoBackend.dto.DemoRequestDTO;
import com.example.demoBackend.service.DemoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/data")
@RequiredArgsConstructor
public class DemoController {

    @Autowired
    private final DemoService demoService;

    @PostMapping
    public DemoResponseDTO create(@RequestBody DemoRequestDTO request) {
        return demoService.create(request);
    }

    @GetMapping("/{id}")
    public DemoResponseDTO get(@PathVariable Integer id) {
        return demoService.getById(id);
    }
}