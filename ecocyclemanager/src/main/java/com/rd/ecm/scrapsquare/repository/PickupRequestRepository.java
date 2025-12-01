package com.rd.ecm.scrapsquare.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rd.ecm.commonEnums.PickupStatus;
import com.rd.ecm.scrapsquare.model.PickupRequest;

public interface PickupRequestRepository extends JpaRepository<PickupRequest, Long> {

    // For customer: list my pickups by phone (latest first)
    List<PickupRequest> findByUser_PhoneNumberOrderByCreatedAtDesc(String phoneNumber);

    // For dashboards: list by status (oldest first)
    List<PickupRequest> findByStatusOrderByCreatedAtAsc(PickupStatus status);

    // For internal service usage (id-based user filtering)
    List<PickupRequest> findByUser_Id(Long userId);

    List<PickupRequest> findByUser_IdAndStatus(Long userId, PickupStatus status);

    // Optional: filter by scheduled date (e.g., today’s pickups)
    List<PickupRequest> findByScheduledDate(LocalDate scheduledDate);

    List<PickupRequest> findByScheduledDateAndStatus(LocalDate scheduledDate, PickupStatus status);

	List<PickupRequest> findByStatus(PickupStatus status);
}
