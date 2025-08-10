package org.pm.patientservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import jdk.jfr.Registered;
import lombok.Data;
import org.pm.patientservice.dto.validators.CreatePatientValidationGroup;

@Data
public class PatientRequestDto {
    @NotBlank(message = "Name cannot be blank")
    @Size(max = 100, message = "Name must be less than 100 characters")
    private String name;

    @NotBlank(message = "Email cannot be blank")
    @Size(max = 100, message = "Email must be less than 100 characters")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Address cannot be blank")
    @Size(max = 255, message = "Address must be less than 255 characters")
    private String address;

    @NotBlank(message = "Date of birth cannot be blank")
    private String dateOfBirth; // Format: YYYY-MM-DD

    @NotBlank(groups = CreatePatientValidationGroup.class, message = "Registered date cannot be blank")
    private String registeredDate; // Format: YYYY-MM-DD

}
