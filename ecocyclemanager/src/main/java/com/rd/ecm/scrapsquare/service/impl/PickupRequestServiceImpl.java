package com.rd.ecm.scrapsquare.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rd.ecm.commonEnums.PickupStatus;
import com.rd.ecm.scrapsquare.model.PickupRequest;
import com.rd.ecm.scrapsquare.model.ScrapItem;
import com.rd.ecm.scrapsquare.repository.PickupRequestRepository;
import com.rd.ecm.scrapsquare.service.PickupRequestService;
import com.rd.ecm.usermanagement.model.User;
import com.rd.ecm.usermanagement.repository.UserRepository;
import com.rd.ecm.util.dto.ApiResponse;

@Service
@Transactional
public class PickupRequestServiceImpl implements PickupRequestService {

    private final PickupRequestRepository pickupRequestRepository;
    private final UserRepository userRepository;

    public PickupRequestServiceImpl(PickupRequestRepository pickupRequestRepository,
                                    UserRepository userRepository) {
        this.pickupRequestRepository = pickupRequestRepository;
        this.userRepository = userRepository;
    }

    @Override
    public ApiResponse<PickupRequest> schedulePickup(PickupRequest request) {
        try {
            // 1. Validate user
            if (request.getUser() == null || request.getUser().getId() == null) {
                return new ApiResponse<>("User ID is required", "ERROR", null);
            }
            
            User user = userRepository.findById(request.getUser().getId())
                    .orElseThrow(() -> new IllegalArgumentException("User not found"));
            request.setUser(user);
            request.setStatus(PickupStatus.PENDING);

            // 2. Safe scrap items handling
            if (request.getScrapItems() != null && !request.getScrapItems().isEmpty()) {
                for (ScrapItem item : request.getScrapItems()) {
                    // DON'T set bidirectional here - let JPA handle via cascade
                    // item.setPickupRequest(request);  // <-- REMOVE THIS LINE
                }
            } else {
                request.setScrapItems(new ArrayList<>()); // Initialize empty list
            }

            PickupRequest saved = pickupRequestRepository.save(request);
            return new ApiResponse<>("Pickup scheduled successfully", "SUCCESS", null);
        } catch (IllegalArgumentException e) {
            return new ApiResponse<>(e.getMessage(), "ERROR", null);
        } catch (Exception e) {
            return new ApiResponse<>("Failed to schedule pickup: " + e.getMessage(), "ERROR", null);
        }
    }


    @Override
    @Transactional(readOnly = true)
    public ApiResponse<PickupRequest> getPickupById(Long id) {
        Optional<PickupRequest> opt = pickupRequestRepository.findById(id);
        if (opt.isEmpty()) {
            return new ApiResponse<>("Pickup request not found", "ERROR", null);
        }
        return new ApiResponse<>("Pickup request fetched", "SUCCESS", opt.get());
    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<List<PickupRequest>> listPickups(Long userId, PickupStatus status) {
        try {
            List<PickupRequest> list;
            if (userId != null && status != null) {
                list = pickupRequestRepository.findByUser_IdAndStatus(userId, status);
            } else if (userId != null) {
                list = pickupRequestRepository.findByUser_Id(userId);
            } else if (status != null) {
                list = pickupRequestRepository.findByStatus(status);
            } else {
                list = pickupRequestRepository.findAll();
            }
            return new ApiResponse<>("Pickup requests listed", "SUCCESS", list);
        } catch (Exception e) {
            return new ApiResponse<>(e.getMessage(), "ERROR", null);
        }
    }

    @Override
    public ApiResponse<PickupRequest> updatePickupDetails(Long id, PickupRequest updatedDetails) {
        try {
            PickupRequest existing = pickupRequestRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Pickup request not found"));

            if (existing.getStatus() != PickupStatus.PENDING) {
                return new ApiResponse<>("Only pending pickups can be updated", "ERROR", null);
            }

            // Safe updates
            if (updatedDetails.getAddress() != null) {
                existing.setAddress(updatedDetails.getAddress());
            }
            if (updatedDetails.getScheduledDate() != null) {
                existing.setScheduledDate(updatedDetails.getScheduledDate());
            }
            if (updatedDetails.getNotes() != null) {
                existing.setNotes(updatedDetails.getNotes());
            }

            // FIXED: Safe scrap items replacement (no bidirectional, no full clear)
            if (updatedDetails.getScrapItems() != null && !updatedDetails.getScrapItems().isEmpty()) {
                // Clear existing (orphanRemoval=true handles DB delete)
                existing.getScrapItems().clear();
                
                // Add new items (NO item.setPickupRequest() - cascade handles it)
                for (ScrapItem item : updatedDetails.getScrapItems()) {
                    existing.getScrapItems().add(item);
                }
            }

            PickupRequest saved = pickupRequestRepository.save(existing);
            return new ApiResponse<>("Pickup details updated", "SUCCESS", saved);
        } catch (IllegalArgumentException e) {
            return new ApiResponse<>(e.getMessage(), "ERROR", null);
        } catch (Exception e) {
            return new ApiResponse<>("Failed to update pickup: " + e.getMessage(), "ERROR", null);
        }
    }

    @Override
    public ApiResponse<PickupRequest> reschedulePickup(Long id, LocalDate newDate) {
        try {
            PickupRequest existing = pickupRequestRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Pickup request not found"));

            if (existing.getStatus() != PickupStatus.PENDING && existing.getStatus() != PickupStatus.CONFIRMED) {
                return new ApiResponse<>("Only pending or confirmed pickups can be rescheduled", "ERROR", null);
            }

            existing.setScheduledDate(newDate);
            PickupRequest saved = pickupRequestRepository.save(existing);
            return new ApiResponse<>("Pickup rescheduled", "SUCCESS", saved);
        } catch (Exception e) {
            return new ApiResponse<>(e.getMessage(), "ERROR", null);
        }
    }

    @Override
    public ApiResponse<PickupRequest> cancelPickup(Long id, String reason) {
        try {
            PickupRequest existing = pickupRequestRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Pickup request not found"));

            if (existing.getStatus() == PickupStatus.COMPLETED) {
                return new ApiResponse<>("Completed pickups cannot be cancelled", "ERROR", null);
            }

            existing.setStatus(PickupStatus.CANCELLED);
            if (reason != null && !reason.isBlank()) {
                String notes = existing.getNotes() == null ? "" : existing.getNotes() + " | ";
                existing.setNotes(notes + "Cancelled: " + reason);
            }

            PickupRequest saved = pickupRequestRepository.save(existing);
            return new ApiResponse<>("Pickup cancelled", "SUCCESS", saved);
        } catch (Exception e) {
            return new ApiResponse<>(e.getMessage(), "ERROR", null);
        }
    }

    @Override
    public ApiResponse<PickupRequest> updateStatus(Long id, PickupStatus status) {
        try {
            PickupRequest existing = pickupRequestRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Pickup request not found"));

            existing.setStatus(status);
            PickupRequest saved = pickupRequestRepository.save(existing);
            return new ApiResponse<>("Pickup status updated to " + status, "SUCCESS", saved);
        } catch (Exception e) {
            return new ApiResponse<>(e.getMessage(), "ERROR", null);
        }
    }

    @Override
    public ApiResponse<Void> deletePickup(Long id) {
        try {
            if (!pickupRequestRepository.existsById(id)) {
                return new ApiResponse<>("Pickup request not found", "ERROR", null);
            }
            pickupRequestRepository.deleteById(id);
            return new ApiResponse<>("Pickup request deleted", "SUCCESS", null);
        } catch (Exception e) {
            return new ApiResponse<>(e.getMessage(), "ERROR", null);
        }
    }
}
