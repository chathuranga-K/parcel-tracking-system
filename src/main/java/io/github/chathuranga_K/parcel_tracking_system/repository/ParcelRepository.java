package io.github.chathuranga_K.parcel_tracking_system.repository;

import io.github.chathuranga_K.parcel_tracking_system.enums.ParcelStatus;
import io.github.chathuranga_K.parcel_tracking_system.model.Parcel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

// Database access for Parcel entity records
public interface ParcelRepository extends JpaRepository<Parcel, Long> {
    Optional<Parcel> findByTrackingId(String trackingId);   // Find a parcel by its tracking ID
    long countParcelsByStatus(ParcelStatus status);

    // Count the number of parcels linked to a specific post office by its ID
    @Query("SELECT COUNT(parcel) FROM Parcel parcel WHERE parcel.originLocation.id = :id OR parcel.destinationLocation.id = :id OR parcel.currentLocation.id = :id")
    long countLinkedParcels(@Param("id") Long id);
}