package com.example.ucy.cs.epl425.HRS.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.ucy.cs.epl425.HRS.entities.Person;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
}

