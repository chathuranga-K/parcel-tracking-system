package io.github.chathuranga_K.parcel_tracking_system.service;

import io.github.chathuranga_K.parcel_tracking_system.model.Parcel;
import io.github.chathuranga_K.parcel_tracking_system.repository.ParcelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParcelService {
    private final ParcelRepository parcelRepository;

    // Parameterized constructor
    public ParcelService(ParcelRepository parcelRepository) {
        this.parcelRepository = parcelRepository;
    }

    // Find and return all Parcels
    public List<Parcel> findAll() {
        return parcelRepository.findAll();
    }

    // Find a Parcel by its ID
    public Parcel findById(Long id) {
        return parcelRepository.findById(id).orElse(null);
    }

    // Saves and updates a Parcel
    public void save(Parcel parcel) {
        parcelRepository.save(parcel);
    }

    // Delete a Parcel by its ID
    public void deleteById(Long id) {
        parcelRepository.deleteById(id);
    }
}