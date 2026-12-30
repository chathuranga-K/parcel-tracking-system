package io.github.chathuranga_K.parcel_tracking_system.repository;

import io.github.chathuranga_K.parcel_tracking_system.enums.ParcelStatus;
import io.github.chathuranga_K.parcel_tracking_system.model.Parcel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Database access for Parcel entity records
public interface ParcelRepository extends JpaRepository<Parcel, Long> {
    Optional<Parcel> findByTrackingId(String trackingId);   // Find a parcel by its tracking ID
    long countParcelsByStatus(ParcelStatus status);
}