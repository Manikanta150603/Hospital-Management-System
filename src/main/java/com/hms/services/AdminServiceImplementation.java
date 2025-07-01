package com.hms.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.entities.Admin;
import com.hms.repositories.AdminRepository;
import com.hms.repositories.PatientRepository;

@Service
public class AdminServiceImplementation implements AdminService {
	
	@Autowired
	AdminRepository adminRepository;
	
	 // Method to get Admin by email (mailId)
    public Admin getAdminByMailId(String mailId) {
        return adminRepository.findByMailId(mailId); // Return null if admin not found
    }

}
