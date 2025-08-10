package org.pm.patientservice.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import lombok.RequiredArgsConstructor;
import org.pm.patientservice.dto.PatientRequestDto;
import org.pm.patientservice.dto.PatientResponseDTO;
import org.pm.patientservice.dto.validators.CreatePatientValidationGroup;
import org.pm.patientservice.exception.EmailAlreadyExistsException;
import org.pm.patientservice.service.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@Tag(name="Patient Service")
public class PatientController {
     private final PatientService patientService;

     @GetMapping("/get-all")
        public ResponseEntity<List<PatientResponseDTO>> getAllPatients() {
            // Fetch all patients from the service
            List<PatientResponseDTO> patient= patientService.getAllPatients();

            return new ResponseEntity<>(patient, HttpStatus.OK);
        }

        @PostMapping("/create")
    public ResponseEntity<PatientResponseDTO> createPatient(@RequestBody @Validated({Default.class, CreatePatientValidationGroup.class}) PatientRequestDto patientRequestDto) throws EmailAlreadyExistsException {
         PatientResponseDTO patientResponseDTO = patientService.createPatient(patientRequestDto);
         return new ResponseEntity<>(patientResponseDTO, HttpStatus.OK);
        }

    @PutMapping("update/{id}")
    public ResponseEntity<PatientResponseDTO> updatePatient(@PathVariable UUID id,
                                                            @Validated({Default.class}) @RequestBody PatientRequestDto patientRequestDto) {

        PatientResponseDTO patientResponseDTO = patientService.updatePatient(id,
                patientRequestDto);

        return ResponseEntity.ok().body(patientResponseDTO);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable UUID id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

}
