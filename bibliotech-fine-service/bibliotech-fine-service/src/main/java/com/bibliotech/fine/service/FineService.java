package com.bibliotech.fine.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.bibliotech.fine.entity.Fine;
import com.bibliotech.fine.repository.FineRepository;

@Service
public class FineService {

    private final FineRepository fineRepository;

    public FineService(FineRepository fineRepository) {
        this.fineRepository = fineRepository;
    }

    // Create fine
    public Fine createFine(Fine fine) {
        return fineRepository.save(fine);
    }

    // Get all fines
    public List<Fine> getAllFines() {
        return fineRepository.findAll();
    }

    // Get fine by ID
    public Optional<Fine> getFineById(Long id) {
        return fineRepository.findById(id);
    }

    // Mark fine as paid
    public Fine payFine(Long id) {

        Fine fine = fineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fine not found"));

        fine.setPaid(true);

        return fineRepository.save(fine);
    }

    // Delete fine
    public void deleteFine(Long id) {
        fineRepository.deleteById(id);
    }
}