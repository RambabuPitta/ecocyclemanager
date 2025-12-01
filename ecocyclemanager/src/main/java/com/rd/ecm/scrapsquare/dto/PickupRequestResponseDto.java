package com.rd.ecm.scrapsquare.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.rd.ecm.commonEnums.PickupStatus;


public class PickupRequestResponseDto {

    private Long id;
    private String userPhone;
    private List<ScrapItemDto> scrapItems;
    private AddressDto address;
    private LocalDate scheduledDate;
    private String scheduledTimeSlot;
    private PickupStatus status;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getUserPhone() {
		return userPhone;
	}
	public void setUserPhone(String userPhone) {
		this.userPhone = userPhone;
	}
	public List<ScrapItemDto> getScrapItems() {
		return scrapItems;
	}
	public void setScrapItems(List<ScrapItemDto> scrapItems) {
		this.scrapItems = scrapItems;
	}
	public AddressDto getAddress() {
		return address;
	}
	public void setAddress(AddressDto address) {
		this.address = address;
	}
	public LocalDate getScheduledDate() {
		return scheduledDate;
	}
	public void setScheduledDate(LocalDate scheduledDate) {
		this.scheduledDate = scheduledDate;
	}
	public String getScheduledTimeSlot() {
		return scheduledTimeSlot;
	}
	public void setScheduledTimeSlot(String scheduledTimeSlot) {
		this.scheduledTimeSlot = scheduledTimeSlot;
	}
	public PickupStatus getStatus() {
		return status;
	}
	public void setStatus(PickupStatus status) {
		this.status = status;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	@Override
	public String toString() {
		return "PickupRequestResponseDto [id=" + id + ", userPhone=" + userPhone + ", scrapItems=" + scrapItems
				+ ", address=" + address + ", scheduledDate=" + scheduledDate + ", scheduledTimeSlot="
				+ scheduledTimeSlot + ", status=" + status + ", notes=" + notes + ", createdAt=" + createdAt
				+ ", updatedAt=" + updatedAt + "]";
	}
    
    

    // getters/setters
}
