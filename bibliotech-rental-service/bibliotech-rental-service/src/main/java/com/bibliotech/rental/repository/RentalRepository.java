package com.bibliotech.rental.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bibliotech.rental.entity.Rental;

public interface RentalRepository extends JpaRepository<Rental, Long> {
}