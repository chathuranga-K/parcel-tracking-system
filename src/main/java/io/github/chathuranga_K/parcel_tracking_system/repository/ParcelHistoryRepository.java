package io.github.chathuranga_K.parcel_tracking_system.repository;

import io.github.chathuranga_K.parcel_tracking_system.model.ParcelHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParcelHistoryRepository extends JpaRepository<ParcelHistory, Long> {
    List<ParcelHistory> findTop10ByOrderByStatusDateDesc();         // Get the latest 10 parcel history records based on parcel status date
}
