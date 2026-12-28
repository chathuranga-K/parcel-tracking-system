package io.github.chathuranga_K.parcel_tracking_system.repository;

import io.github.chathuranga_K.parcel_tracking_system.model.Parcel;
import org.springframework.data.jpa.repository.JpaRepository;

// Database access for Parcel entity records
public interface ParcelRepository extends JpaRepository<Parcel, Long> {
}