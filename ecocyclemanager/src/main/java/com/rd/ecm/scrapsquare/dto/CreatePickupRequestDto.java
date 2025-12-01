package com.rd.ecm.scrapsquare.dto;
import java.time.LocalDate;
import java.util.List;


public class CreatePickupRequestDto {

    private String userPhone; // or userId/JWT

    private List<ScrapItemDto> scrapItems;

    private AddressDto address;

    private LocalDate scheduledDate;

    private String scheduledTimeSlot;

    private String notes;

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

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	@Override
	public String toString() {
		return "CreatePickupRequestDto [userPhone=" + userPhone + ", scrapItems=" + scrapItems + ", address=" + address
				+ ", scheduledDate=" + scheduledDate + ", scheduledTimeSlot=" + scheduledTimeSlot + ", notes=" + notes
				+ "]";
	}
    
    

    // getters/setters
}
