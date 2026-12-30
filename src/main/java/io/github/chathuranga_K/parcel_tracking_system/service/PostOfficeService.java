package io.github.chathuranga_K.parcel_tracking_system.service;

import io.github.chathuranga_K.parcel_tracking_system.model.PostOffice;
import io.github.chathuranga_K.parcel_tracking_system.repository.PostOfficeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostOfficeService {
    // Declare a private final field for PostOfficeRepository
    private final PostOfficeRepository postOfficeRepository;

    // Constructor injection for PostOfficeRepository
    public PostOfficeService(PostOfficeRepository repository) {
        this.postOfficeRepository = repository;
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
        postOfficeRepository.deleteById(id);
    }

    // Count the number of active post offices
    public long countActivePostOffices() {
        return postOfficeRepository.countByIsActiveTrue();
    }
}
