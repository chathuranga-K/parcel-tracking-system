package io.github.chathuranga_K.parcel_tracking_system.service;

import io.github.chathuranga_K.parcel_tracking_system.model.PostOffice;
import io.github.chathuranga_K.parcel_tracking_system.repository.ParcelRepository;
import io.github.chathuranga_K.parcel_tracking_system.repository.PostOfficeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostOfficeService {
    // Declare a private final field for PostOfficeRepository
    private final PostOfficeRepository postOfficeRepository;
    private final ParcelRepository parcelRepository;

    public PostOfficeService(PostOfficeRepository repository, ParcelRepository parcelRepository) {
        this.postOfficeRepository = repository;
        this.parcelRepository = parcelRepository;
    }

    // Find and return all PostOffices
    public List<PostOffice> findAll() {
        return postOfficeRepository.findAll();
    }

    // Find a PostOffice by its ID
    public PostOffice findById(Long id) {
        return postOfficeRepository.findById(id).orElse(null);
    }

    // Saves and updates a PostOffice
    public void save(PostOffice postOffice) {
        postOfficeRepository.save(postOffice);
    }

    // Delete a PostOffice by its ID
    public void deleteById(Long id) {

        long parcelCount = parcelRepository.countLinkedParcels(id);

        // Check if there are any parcels linked to the post office before deletion
        if (parcelCount > 0) {
            throw new IllegalArgumentException("This post office has parcels linked to it and cannot be deleted.");
        }
        else {
            postOfficeRepository.deleteById(id);
        }
    }

    // Count the number of active post offices
    public long countActivePostOffices() {
        return postOfficeRepository.countByIsActiveTrue();
    }
}
