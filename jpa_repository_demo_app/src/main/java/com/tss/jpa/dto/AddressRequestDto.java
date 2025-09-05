package com.tss.jpa.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class AddressRequestDto {

    @NotBlank(message = "City is required")
    @Size(min = 2, max = 50, message = "City name must be between 2 and 50 characters")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "City should contain only alphabets and spaces")
    private String city;

    @NotBlank(message = "State is required")
    @Size(min = 2, max = 50, message = "State name must be between 2 and 50 characters")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "State should contain only alphabets and spaces")
    private String state;

    @NotNull(message = "Pincode is required")
    @Min(value = 100000, message = "Pincode must be a 6-digit number")
    @Max(value = 999999, message = "Pincode must be a 6-digit number")
    private Integer pincode;
}
