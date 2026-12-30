package io.github.chathuranga_K.parcel_tracking_system.repository;

// import PostOffice model class
import io.github.chathuranga_K.parcel_tracking_system.model.PostOffice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostOfficeRepository extends JpaRepository<PostOffice, Long> {
    long countByIsActiveTrue();     // Count the number of actice post offices
}