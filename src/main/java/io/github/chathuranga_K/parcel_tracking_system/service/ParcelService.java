package io.github.chathuranga_K.parcel_tracking_system.service;

import io.github.chathuranga_K.parcel_tracking_system.enums.ParcelStatus;
import io.github.chathuranga_K.parcel_tracking_system.model.Parcel;
import io.github.chathuranga_K.parcel_tracking_system.repository.ParcelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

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

    // Generate a random tracking ID
    public String generateTrackingId() {
        return "PCL" + UUID.randomUUID().toString().substring(0,6).toUpperCase();
    }

    // Update the status of a Parcel with the given ID
    public void updateStatus(Long parcelId, ParcelStatus parcelStatus) {
        Parcel parcel = findById(parcelId);
        if (parcel == null) {
            throw new IllegalArgumentException("Parcel not found with ID: " + parcelId);
        }
        if (!parcel.getStatus().getNextStatuses().contains(parcelStatus)) {
            throw new IllegalArgumentException("Cannot update status from " + parcel.getStatus() + " to " + parcelStatus + ".");
        }

        // Save the updated parcel with the new status
        parcel.setStatus(parcelStatus);
        save(parcel);
    }
}