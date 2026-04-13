package com.example.ucy.cs.epl425.HRS.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ucy.cs.epl425.HRS.entities.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
}
