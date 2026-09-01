package com.realestate.due_diligence_agent.controller;

import com.realestate.due_diligence_agent.entity.Property;
import com.realestate.due_diligence_agent.service.PropertyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.realestate.due_diligence_agent.dto.AddressValidationRequest;
import com.realestate.due_diligence_agent.dto.AddressValidationResponse;
import com.realestate.due_diligence_agent.service.OpenCageService;
import java.util.List;

@RestController
@RequestMapping("/api/properties")
@RequiredArgsConstructor
public class PropertyController {

    private final PropertyService propertyService;
private final OpenCageService openCageService;
    @PostMapping
    public ResponseEntity<Property> createProperty(@RequestBody Property property) {
        return new ResponseEntity<>(
                propertyService.createProperty(property),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<List<Property>> getAllProperties() {
        return ResponseEntity.ok(propertyService.getAllProperties());
    }

    // Search properties by address
    @GetMapping("/search")
    public ResponseEntity<List<Property>> searchProperties(
            @RequestParam String address) {

        return ResponseEntity.ok(
                propertyService.searchPropertiesByAddress(address)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Property> getPropertyById(@PathVariable Long id) {
        return ResponseEntity.ok(propertyService.getPropertyById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Property> updateProperty(
            @PathVariable Long id,
            @RequestBody Property property) {

        return ResponseEntity.ok(
                propertyService.updateProperty(id, property)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long id) {
        propertyService.deleteProperty(id);
        return ResponseEntity.noContent().build();
    }
    @PostMapping("/validate_address")
    public ResponseEntity<AddressValidationResponse> validateAddress(
            @RequestBody AddressValidationRequest request) {

        if (request.getAddress() == null ||
                request.getAddress().trim().isEmpty()) {

            return ResponseEntity.badRequest().build();
        }

        AddressValidationResponse response =
                openCageService.validateAddress(request.getAddress());

        return ResponseEntity.ok(response);
    }
}