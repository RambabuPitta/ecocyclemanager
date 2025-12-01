package com.rd.ecm.scrapsquare.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.rd.ecm.scrapsquare.model.PickupRequest;
import com.rd.ecm.EcocyclemanagerApplication;
import com.rd.ecm.commonEnums.PickupStatus;
import com.rd.ecm.util.dto.ApiResponse;
import com.rd.ecm.scrapsquare.service.PickupRequestService;

@RestController
@RequestMapping("/api/pickup-requests")
public class PickupRequestController {

    private final EcocyclemanagerApplication ecocyclemanagerApplication;

    @Autowired
    private PickupRequestService pickupRequestService;

    PickupRequestController(EcocyclemanagerApplication ecocyclemanagerApplication) {
        this.ecocyclemanagerApplication = ecocyclemanagerApplication;
    }

    /**
     * Customer schedules a new pickup.
     */
    @PostMapping("/schedulePickup")
    public ApiResponse<PickupRequest> schedulePickup(@RequestBody PickupRequest request) {
    	
    	System.out.println("pickup request");
    	
        return pickupRequestService.schedulePickup(request);
    }

    /**
     * Get a single pickup request by id.
     */
    @GetMapping("/pickup/{id}")
    public ApiResponse<PickupRequest> getPickupById(@PathVariable Long id) {
        return pickupRequestService.getPickupById(id);
    }

    /**
     * List pickup requests.
     * - Filter by userId for customer history.
     * - Filter by status for admin/collector dashboard.
     */
    @GetMapping("/pickupLists")
    public ApiResponse<List<PickupRequest>> listPickups(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) PickupStatus status) {
        return pickupRequestService.listPickups(userId, status);
    }

    /**
     * Customer updates address / notes / scheduledDate before processing.
     */
    @PatchMapping("/{id}/update-details")
    public ApiResponse<PickupRequest> updatePickupDetails(
            @PathVariable Long id,
            @RequestBody PickupRequest updatedDetails) {
        return pickupRequestService.updatePickupDetails(id, updatedDetails);
    }

    /**
     * Customer reschedules the pickup date (and optionally time slot later).
     */
    @PatchMapping("/{id}/reschedule")
    public ApiResponse<PickupRequest> reschedulePickup(
            @PathVariable Long id,
            @RequestBody PickupRequest rescheduleData) {
        return pickupRequestService.reschedulePickup(id, rescheduleData.getScheduledDate());
    }

    /**
     * Customer cancels the pickup.
     */
    @PatchMapping("/{id}/cancel")
    public ApiResponse<PickupRequest> cancelPickup(@PathVariable Long id,
                                                   @RequestParam(required = false) String reason) {
        return pickupRequestService.cancelPickup(id, reason);
    }

    /**
     * Collector / admin accepts the pickup request.
     */
    @PatchMapping("/{id}/accept")
    public ApiResponse<PickupRequest> acceptPickup(@PathVariable Long id) {
        return pickupRequestService.updateStatus(id, PickupStatus.CONFIRMED);
    }

    /**
     * Collector / admin marks pickup as completed.
     */
    @PatchMapping("/{id}/complete")
    public ApiResponse<PickupRequest> completePickup(@PathVariable Long id) {
        return pickupRequestService.updateStatus(id, PickupStatus.COMPLETED);
    }
}
