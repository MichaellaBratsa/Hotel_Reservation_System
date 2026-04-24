package com.example.ucy.cs.epl425.HRS.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.ucy.cs.epl425.HRS.entities.Person;
import com.example.ucy.cs.epl425.HRS.entities.Reservation;
import com.example.ucy.cs.epl425.HRS.repositories.PersonRepository;
import com.example.ucy.cs.epl425.HRS.repositories.ReservationRepository;

@Service
public class ReservationService {

    @Autowired
    ReservationRepository reservationRepository;

    @Autowired
    PersonRepository personRepository;

    public Reservation createReservation(Reservation reservation, Long pid) {

        Person person = personRepository.findById(pid)
                .orElseThrow(() -> new RuntimeException("Person not found"));

        reservation.setPerson(person);

        return reservationRepository.save(reservation);
    }

    public Reservation getReservationById(Long id) {
        Optional<Reservation> reservation = this.reservationRepository.findById(id);
        if (reservation.isPresent())
            return reservation.get();
        else
            return null;
    }

    public Reservation updateReservation(Long id, Reservation reservationDetails) {

        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        reservation.setStartDate(reservationDetails.getStartDate());
        reservation.setEndDate(reservationDetails.getEndDate());
        reservation.setValid(reservationDetails.isValid());

        return reservationRepository.save(reservation);
    }

    public void deleteReservationById(long id) {
        this.reservationRepository.deleteById(id);
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public List<Reservation> findByValid(Boolean valid) {
        return reservationRepository.findByValid(valid);
    }

    public List<Reservation> findByDateRange(LocalDate startDate, LocalDate endDate) {
        return reservationRepository
                .findByStartDateGreaterThanEqualAndEndDateLessThanEqual(startDate, endDate);
    }

    public List<Reservation> findByDateRangeAndValid(
            LocalDate startDate, LocalDate endDate, Boolean valid) {

        return reservationRepository
                .findByStartDateGreaterThanEqualAndEndDateLessThanEqualAndValid(
                        startDate, endDate, valid);
    }

    public List<Reservation> findByPerson(String username) {
        return reservationRepository.findByPersonUsername(username);
    }

}
