package com.example.ucy.cs.epl425.HRS.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ucy.cs.epl425.HRS.entities.Person;
import com.example.ucy.cs.epl425.HRS.entities.Reservation;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByValid(Boolean valid);

    List<Reservation> findByStartDateGreaterThanEqualAndEndDateLessThanEqual(
            LocalDate startDate, LocalDate endDate);

    List<Reservation> findByStartDateGreaterThanEqualAndEndDateLessThanEqualAndValid(
            LocalDate startDate, LocalDate endDate, Boolean valid);

    List<Reservation> findByPersonUsername(String username);
}
