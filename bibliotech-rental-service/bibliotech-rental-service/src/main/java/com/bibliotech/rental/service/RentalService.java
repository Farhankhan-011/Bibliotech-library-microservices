package com.bibliotech.rental.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.bibliotech.rental.entity.Rental;
import com.bibliotech.rental.repository.RentalRepository;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;

    public RentalService(RentalRepository rentalRepository) {
        this.rentalRepository = rentalRepository;
    }

    // Create a new rental
    public Rental createRental(Rental rental) {
        return rentalRepository.save(rental);
    }

    // Get all rentals
    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }

    // Get rental by ID
    public Optional<Rental> getRentalById(Long id) {
        return rentalRepository.findById(id);
    }

    // Return a book
    public Rental returnBook(Long id) {

        Rental rental = rentalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rental not found"));

        rental.setReturnDate(java.time.LocalDate.now());

        return rentalRepository.save(rental);
    }

    // Delete rental
    public void deleteRental(Long id) {
        rentalRepository.deleteById(id);
    }
}