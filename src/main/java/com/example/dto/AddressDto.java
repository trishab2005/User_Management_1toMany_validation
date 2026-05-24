package com.example.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AddressDto {

    @NotBlank(message = "City required")
    @Pattern(regexp = "^[A-Za-z]+$",message = "city must contain alphabet")
    private String city;

    @NotBlank(message = "State required")
    @Pattern(regexp = "^[A-Zz-z]+$",message = "State must contain alphabet")
    private String state;

    @NotBlank(message = "PinCode required")
    @Pattern(regexp = "^[0-9]{6}+$",message = "pin code must contain 6 digits")
    private String pin_code;

}
