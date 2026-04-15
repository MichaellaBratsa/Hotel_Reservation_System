package com.example.ucy.cs.epl425.HRS.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ucy.cs.epl425.HRS.entities.Reservation;
import com.example.ucy.cs.epl425.HRS.services.ReservationService;

@RestController
@RequestMapping("/api")
public class ReservationController {

    @Autowired
    ReservationService reservationService;

    @PostMapping("/reservations/persons/{pid}")
    // Προσοχή: Το κάναμε ResponseEntity<?> για να μπορεί να επιστρέψει το κείμενο του λάθους!
    public ResponseEntity<?> createReservation(@PathVariable Long pid, @RequestBody Reservation reservation) {
        try {
            Reservation saved = reservationService.createReservation(reservation, pid);
            return new ResponseEntity<>(saved, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Wrong " + e.getMessage() + " | Reason: " + e.getCause(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}