package org.example.javaprojectpizza.service;

import org.example.javaprojectpizza.entity.Size;
import org.example.javaprojectpizza.repository.SizeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SizeService {

    private final SizeRepository sizeRepository;

    public SizeService(SizeRepository sizeRepository) {
        this.sizeRepository = sizeRepository;
    }

    @Transactional(readOnly = true)
    public List<Size> findAllActive() {
        return sizeRepository.findByDeletedAtIsNullOrderByDiameterCmAsc();
    }
}