package com.company.UtInspection.controller;
import com.company.UtInspection.entitys.Admin;
import com.company.UtInspection.service.AdminServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/api/admin")
    public class AdminController {

        @Autowired
        private AdminServiceImpl adminService;

        // Create new Admin
        @PostMapping("/insert")
        public Admin createAdmin(@RequestBody Admin admin){
            return adminService.saveAdmin(admin);
        }

        // Get all Admins
        @GetMapping("/all")
        public List<Admin> getAllAdmins() {
            return adminService.getAllAdmins();
        }

        // Get Admin by ID
        @GetMapping("/{id}")
        public Admin getAdminById(@PathVariable Long id){
            return adminService.getAdminById(id);
        }

        // Update Admin
        @PutMapping("/update/{id}")
        public Admin updateAdmin(@PathVariable Long id, @RequestBody Admin admin){
            return adminService.updateAdmin(id, admin);
        }

        // Delete Admin
        @DeleteMapping("/delete/{id}")
        public String deleteAdmin(@PathVariable Long id){
            adminService.deleteAdmin(id);
            return "Admin with id " + id + " deleted successfully";
        }
    }



