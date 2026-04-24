package com.example.ucy.cs.epl425.HRS.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ucy.cs.epl425.HRS.entities.Person;
import com.example.ucy.cs.epl425.HRS.entities.Reservation;
import com.example.ucy.cs.epl425.HRS.services.PersonService;
import com.example.ucy.cs.epl425.HRS.services.ReservationService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api")
public class ReservationController {

    @Autowired
    ReservationService reservationService;

    @Autowired
    PersonService personService;

    @GetMapping("/reservations")
    public ResponseEntity<List<Reservation>> getReservations(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) Boolean valid) {

        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String username = auth.getName();

            boolean isManager = auth.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("MANAGER"));

            List<Reservation> reservations;

            if (isManager) {
                if (startDate != null && endDate != null && valid != null) {
                    reservations = reservationService.findByDateRangeAndValid(startDate, endDate, valid);
                } else if (startDate != null && endDate != null) {
                    reservations = reservationService.findByDateRange(startDate, endDate);
                } else if (valid != null) {
                    reservations = reservationService.findByValid(valid);
                } else {
                    reservations = reservationService.getAllReservations();
                }
            } else {
                reservations = reservationService.findByPerson(username);
            }

            if (reservations == null || reservations.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(reservations);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping("/reservations/persons/{pid}")
    public ResponseEntity<?> createReservation(@PathVariable Long pid,
            @RequestBody Reservation reservation) { 
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String username = auth.getName();

            Person currentUser = personService.findByPerson(username); 

            boolean isManager = auth.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("MANAGER"));

            if (!isManager && !currentUser.getId().equals(pid)) {
                return new ResponseEntity<>("You can only create reservations for yourself.",
                        HttpStatus.FORBIDDEN);
            }

            Reservation saved = reservationService.createReservation(reservation, pid);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);

        } catch (Exception e) {
            return new ResponseEntity<>("Error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/reservations/{id}")
    public ResponseEntity<Reservation> getReservationById(@PathVariable("id") long id) {
        Reservation reservation = reservationService.getReservationById(id);
        if (reservation != null) {
            return new ResponseEntity<>(reservation, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/reservations/{id}")
    public ResponseEntity<Reservation> updateReservation(@PathVariable Long id,
            @RequestBody Reservation reservationDetails) {
        try {
            Reservation reservationUpdate = reservationService.updateReservation(id, reservationDetails);
            return new ResponseEntity<>(reservationUpdate, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/reservations/{id}")
    public ResponseEntity<Object> deleteReservationById(@PathVariable("id") long id) {
        Reservation reservation = reservationService.getReservationById(id);

        if (reservation != null) {
            reservationService.deleteReservationById(id);
            return new ResponseEntity<>("Reservation with ID " + id + " deleted successfully!", HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/reservations")
    public ResponseEntity<Object> deleteAllReservations() {
        try {
            List<Reservation> reservations;

            reservations = reservationService.getAllReservations();
            if (reservations.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            }

            for (Reservation r : reservations) {
                long id = r.getId();
                reservationService.deleteReservationById(id);
            }

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body("All persons deletedsuccessfully!");
    }
}