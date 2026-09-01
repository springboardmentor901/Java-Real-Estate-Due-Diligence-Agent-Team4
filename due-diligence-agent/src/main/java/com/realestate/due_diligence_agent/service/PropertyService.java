package com.realestate.due_diligence_agent.service;

import com.realestate.due_diligence_agent.entity.Property;
import com.realestate.due_diligence_agent.repository.PropertyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PropertyService {

    private final PropertyRepository propertyRepository;

    public Property createProperty(Property property) {
        return propertyRepository.save(property);
    }

    public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }

    public Property getPropertyById(Long id) {
        return propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found"));
    }

    public List<Property> searchPropertiesByAddress(String address) {
        return propertyRepository.findByAddressContainingIgnoreCase(address);
    }

    public Property updateProperty(Long id, Property property) {
        Property existingProperty = getPropertyById(id);

        existingProperty.setTitle(property.getTitle());
        existingProperty.setAddress(property.getAddress());
        existingProperty.setCity(property.getCity());
        existingProperty.setState(property.getState());
        existingProperty.setPropertyType(property.getPropertyType());
        existingProperty.setPrice(property.getPrice());
        existingProperty.setArea(property.getArea());
        existingProperty.setDescription(property.getDescription());

        return propertyRepository.save(existingProperty);
    }

    public void deleteProperty(Long id) {
        Property property = getPropertyById(id);
        propertyRepository.delete(property);
    }
}