package com.hms.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.hms.entities.Admin;
import com.hms.services.AdminService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {
	
	
	@Autowired
	AdminService adminService;
	
	
	
	// Admin Login
	@PostMapping("/adminlogin")
	public String login(
	        @RequestParam("mailId") String mailId,
	        @RequestParam("password") String password,
	        Model model, HttpSession session) {

	    System.out.println(mailId + "    " + password);

	    // Get Admin by email
	    Admin admin = adminService.getAdminByMailId(mailId);

	    System.out.println("Login - Admin object: " + admin);

	    // Store the logged-in admin in the session
	    session.setAttribute("loggedInAdmin", admin);

	    Admin loggedInAdmin = (Admin) session.getAttribute("loggedInAdmin");
	    System.out.println(loggedInAdmin);

	    // Validate admin credentials
	    if (admin != null && admin.getPassword().equals(password)) {
	        // Successful login
	        return "adminDashboard"; // Redirect to the admin dashboard
	    } else {
	        // Login failed
	        model.addAttribute("error", "Invalid email or password. Please try again.");
	        return "adminLogin"; // Redirect back to login page
	    }
	}
	
	//Log out
    @GetMapping("/adminlogout")
    public String logout(HttpSession session) {
        // Invalidate the session
        session.invalidate();

        // Redirect to the login page
        return "adminLogin";
    }


}
