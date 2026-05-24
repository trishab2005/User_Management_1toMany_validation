package com.example.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder

public class UserDto {

    @NotBlank(message = "name required")
    @Pattern(regexp = "^[A-Za-z]+$",message = "name must contain alphabet")
    private String full_name;

    @NotBlank(message = "email required")
    @Email(message = "invalid email")
    private String email;

    @NotBlank(message = "Phone required")
    @Pattern(regexp = "^[6-9][0-9]{9}+$",message = "invalid Indian phone number")
    private String phone;

    @Min(value = 18,message = "minimum age must be 18 years")
    @Max(value = 60,message = "Maximum age should be 60 years")
    private Integer age;

    @Valid
    private AddressDto addressDto;

}
