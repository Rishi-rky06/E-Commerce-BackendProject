package com.example.Minor_Project.controller;

import com.example.Minor_Project.dto.CreateCompanyRequestsDto;
import com.example.Minor_Project.dto.CreateResponseDTO;
import com.example.Minor_Project.dto.ResponseDTO;
import com.example.Minor_Project.dto.SellerDTO;
import com.example.Minor_Project.exception.NotFoundException;
import com.example.Minor_Project.service.AdminService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/admin")
public class AdminController {
    private static Logger LOGGER = LoggerFactory.getLogger(AdminController.class);

    @Autowired
    private AdminService adminService;

    @PostMapping("/company")
    public ResponseEntity<CreateResponseDTO> createCompany(@RequestBody CreateCompanyRequestsDto companyRequest){
        LOGGER.info("Creating company");
        return ResponseEntity.ok(adminService.createCompany(companyRequest));
    }

    @PostMapping("/seller")
    public ResponseEntity<CreateResponseDTO> createSeller(@RequestBody @Valid SellerDTO sellerDTO){
        LOGGER.info("Creating seller");
        return ResponseEntity.ok(adminService.createSeller(sellerDTO));
    }
    @GetMapping("/seller")
    public ResponseEntity<List<SellerDTO>> getAllSellers(){
        LOGGER.info("Getting all sellers");
        return ResponseEntity.ok(adminService.getAllSellers());
    }

    @DeleteMapping("/seller/{id}")
    public ResponseEntity<ResponseDTO> deleteSeller(@PathVariable Long id) throws ChangeSetPersister.NotFoundException, NotFoundException {
        return ResponseEntity.ok(adminService.deleteSeller(id));
    }
}
// admin password : amit123

