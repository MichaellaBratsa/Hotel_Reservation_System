package com.example.ucy.cs.epl425.HRS.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ucy.cs.epl425.HRS.repositories.RoleRepository;


@Service
public class RoleService {

    @Autowired
    RoleRepository roleRepository;
    
}

