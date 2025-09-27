package com.example.Minor_Project.service;

import com.example.Minor_Project.dto.CreateCompanyRequestsDto;
import com.example.Minor_Project.dto.CreateResponseDTO;
import com.example.Minor_Project.dto.ResponseDTO;
import com.example.Minor_Project.dto.SellerDTO;
import com.example.Minor_Project.entity.Company;
import com.example.Minor_Project.entity.Role;
import com.example.Minor_Project.entity.User;
import com.example.Minor_Project.exception.NotFoundException;
import com.example.Minor_Project.repo.CompanyRepo;
import com.example.Minor_Project.repo.UserRepo;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminService {
    @Autowired
    private EntityManager entityManager;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private CompanyRepo companyRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public CreateResponseDTO createCompany(CreateCompanyRequestsDto companyRequestDto){
        Company company = new Company();
        company.setName(companyRequestDto.getName());
        company.setActive(true);
        entityManager.persist(company);
        CreateResponseDTO response =  new CreateResponseDTO();
        response.setId(company.getId());
        return response;
    }

    @Transactional
    public CreateResponseDTO createSeller(SellerDTO sellerDTO){
        Company company = companyRepo.findById(sellerDTO.getCompanyId()).get();
        if(company == null){
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST,"Company Does not exist");
        }
        User seller = new User();
        seller.setName(sellerDTO.getName());
        seller.setCompany(company);
        seller.setEmail(sellerDTO.getEmail());
        seller.setRole(Role.SELLER);
        seller.setPassword(passwordEncoder.encode(sellerDTO.getPassword()));
        entityManager.persist(seller);
        CreateResponseDTO response =  new CreateResponseDTO();
        response.setId(seller.getId());
        return response;
    }


    public List<SellerDTO> getAllSellers(){
        List<User> userList = userRepo.findByRole(Role.SELLER);
        List<SellerDTO> result = new ArrayList<>();
        for(User user: userList){
            SellerDTO sellerDTO = SellerDTO.builder()
                    .email(user.getEmail())
                    .name(user.getName())
                    .companyId(user.getCompany().getId())
                    .build();
            result.add(sellerDTO);
        }
        return result;
    }

    public ResponseDTO deleteSeller(Long id) throws NotFoundException {
        User user = userRepo.findById(id).orElseThrow(()->new NotFoundException("Seller Does not exist. Please correct sellerId"));
        userRepo.deleteById(id);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setMsg("Seller Deleted");
        responseDTO.setStatusCode("123-D");
        return responseDTO;
    }

}
