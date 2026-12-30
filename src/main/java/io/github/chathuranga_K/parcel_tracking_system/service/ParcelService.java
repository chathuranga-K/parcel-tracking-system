package io.github.chathuranga_K.parcel_tracking_system.service;

import io.github.chathuranga_K.parcel_tracking_system.enums.ParcelStatus;
import io.github.chathuranga_K.parcel_tracking_system.model.Parcel;
import io.github.chathuranga_K.parcel_tracking_system.model.ParcelHistory;
import io.github.chathuranga_K.parcel_tracking_system.repository.ParcelHistoryRepository;
import io.github.chathuranga_K.parcel_tracking_system.repository.ParcelRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ParcelService {
    private final ParcelRepository parcelRepository;
    private final ParcelHistoryRepository parcelHistoryRepository;

    // Parameterized constructor
    public ParcelService(ParcelRepository parcelRepository, ParcelHistoryRepository parcelHistoryRepository) {
        this.parcelRepository = parcelRepository;
        this.parcelHistoryRepository = parcelHistoryRepository;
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

        // Set the updated parcel status
        parcel.setStatus(parcelStatus);
        // Save the parcel history
        parcelHistoryRepository.save(new ParcelHistory(parcel, parcelStatus, parcel.getCurrentLocation(), LocalDateTime.now(), "Status changed to " + parcelStatus));
        // Save the updated parcel
        save(parcel);
    }

    // Get the history of a Parcel by given ID
    public List<ParcelHistory> getHistory(Long parcelId) {
        return parcelHistoryRepository.findAll().stream()                                       // Get all parcel history records
                .filter(history -> history.getParcel().getId().equals(parcelId))    // Filter the history for the specified parcel ID
                .sorted(Comparator.comparing(ParcelHistory::getStatusDate).reversed())          // Sort the history by status date in descending order
                .toList();
    }

    // Find a Parcel by its tracking ID
    public Optional<Parcel> findByTrackingId(String trackingId) {
        return parcelRepository.findByTrackingId(trackingId);
    }

    public long countParcelsByStatus(ParcelStatus status) {
        return parcelRepository.countParcelsByStatus(status);
    }

    public List<ParcelHistory> getRecentUpdates() {
        return parcelHistoryRepository.findTop10ByOrderByStatusDateDesc();
    }


}