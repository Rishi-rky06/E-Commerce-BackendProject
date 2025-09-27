package com.example.Minor_Project.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SellerDTO {
    @NotNull
    @Size(min=3)
    private String name;
    @NotNull
    @Email
    private String email;
    @NotNull
    private Long companyId;
    @NotNull
    private String password;
}
