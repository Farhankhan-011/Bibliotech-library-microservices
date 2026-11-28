package com.bibliotech.fine.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bibliotech.fine.entity.Fine;
import com.bibliotech.fine.service.FineService;

@RestController
@RequestMapping("/api/fines")
public class FineController {

    private final FineService fineService;

    public FineController(FineService fineService) {
        this.fineService = fineService;
    }

    // Create fine
    @PostMapping
    public Fine createFine(@RequestBody Fine fine) {
        return fineService.createFine(fine);
    }

    // Get all fines
    @GetMapping
    public List<Fine> getAllFines() {
        return fineService.getAllFines();
    }

    // Get fine by ID
    @GetMapping("/{id}")
    public ResponseEntity<Fine> getFineById(@PathVariable Long id) {

        return fineService.getFineById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Pay fine
    @PutMapping("/{id}/pay")
    public ResponseEntity<Fine> payFine(@PathVariable Long id) {

        try {
            return ResponseEntity.ok(fineService.payFine(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete fine
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFine(@PathVariable Long id) {

        fineService.deleteFine(id);

        return ResponseEntity.noContent().build();
    }
}