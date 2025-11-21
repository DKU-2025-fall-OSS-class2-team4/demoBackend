package com.example.demoBackend.service;

import com.example.demoBackend.dto.DemoResponseDTO;
import com.example.demoBackend.dto.DemoRequestDTO;
import com.example.demoBackend.entity.DemoEntity;
import com.example.demoBackend.repository.DemoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DemoService {

    @Autowired
    private final DemoRepository demoRepository;

    public DemoResponseDTO create(DemoRequestDTO request) {
        DemoEntity entity = new DemoEntity();
        entity.setContent(request.getContent());

        DemoEntity saved = demoRepository.save(entity);

        return new DemoResponseDTO(saved.getDataId(), saved.getContent());
    }

    public DemoResponseDTO getById(Integer id) {
        DemoEntity entity = demoRepository.findById(id)
                .orElse(null);

        if (entity == null) return null;

        return new DemoResponseDTO(entity.getDataId(), entity.getContent());
    }
}