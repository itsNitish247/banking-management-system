package com.nitish.bankingsystem.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
@Schema(description = "Customer creation request")
public class CustomerRequest {

    @Schema(example = "Nitish")
    @NotBlank
    private String firstName;

    @Schema(example = "Kumar")
    @NotBlank
    private String lastName;

    @Schema(example = "nitish@gmail.com")
    @Email
    private String email;

    @Schema(example = "9902955173")
    private String phone;

    @Schema(example = "Bangalore")
    private String address;
}