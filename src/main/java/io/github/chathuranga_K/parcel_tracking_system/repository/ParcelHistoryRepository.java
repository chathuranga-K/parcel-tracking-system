package io.github.chathuranga_K.parcel_tracking_system.repository;

import io.github.chathuranga_K.parcel_tracking_system.model.ParcelHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParcelHistoryRepository extends JpaRepository<ParcelHistory, Long> {
}
