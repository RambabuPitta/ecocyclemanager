package com.rd.ecm.scrapsquare.service;

import java.time.LocalDate;
import java.util.List;

import com.rd.ecm.scrapsquare.model.PickupRequest;
import com.rd.ecm.commonEnums.PickupStatus;
import com.rd.ecm.util.dto.ApiResponse;

public interface PickupRequestService {

    ApiResponse<PickupRequest> schedulePickup(PickupRequest request);

    ApiResponse<PickupRequest> getPickupById(Long id);

    ApiResponse<List<PickupRequest>> listPickups(Long userId, PickupStatus status);

    ApiResponse<PickupRequest> updatePickupDetails(Long id, PickupRequest updatedDetails);

    ApiResponse<PickupRequest> reschedulePickup(Long id, LocalDate newDate);

    ApiResponse<PickupRequest> cancelPickup(Long id, String reason);

    ApiResponse<PickupRequest> updateStatus(Long id, PickupStatus status);

    ApiResponse<Void> deletePickup(Long id);
}
