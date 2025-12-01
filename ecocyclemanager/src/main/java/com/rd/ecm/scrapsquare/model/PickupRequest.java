package com.rd.ecm.scrapsquare.model;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.rd.ecm.commonEnums.PickupStatus;
import com.rd.ecm.usermanagement.model.User;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "pickup_requests")
@Data
public class PickupRequest {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Who created this request
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "pickupRequest", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore  // Prevents JSON serialization loop
    @ToString.Exclude  // Prevents toString() loop
    private List<ScrapItem> scrapItems;

    // Embedded address
    @Embedded
    private PickupAddress address;

    // Schedule
    private LocalDate scheduledDate;

//    @Column(length = 20)
//    private String scheduledTimeSlot; // e.g. "10:00-12:00"

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PickupStatus status = PickupStatus.PENDING;

    @Column(length = 500)
    private String notes;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<ScrapItem> getScrapItems() {
		return scrapItems;
	}

	public void setScrapItems(List<ScrapItem> scrapItems) {
		this.scrapItems = scrapItems;
	}

	public PickupAddress getAddress() {
		return address;
	}

	public void setAddress(PickupAddress address) {
		this.address = address;
	}

	public LocalDate getScheduledDate() {
		return scheduledDate;
	}

	public void setScheduledDate(LocalDate scheduledDate) {
		this.scheduledDate = scheduledDate;
	}

//	public String getScheduledTimeSlot() {
//		return scheduledTimeSlot;
//	}
//
//	public void setScheduledTimeSlot(String scheduledTimeSlot) {
//		this.scheduledTimeSlot = scheduledTimeSlot;
//	}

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
		return "PickupRequest [id=" + id + ", user=" + user + ", scrapItems=" + scrapItems + ", address=" + address
				+ ", scheduledDate=" + scheduledDate + ", status=" + status + ", notes=" + notes + ", createdAt="
				+ createdAt + ", updatedAt=" + updatedAt + "]";
	}
	
	
    
    
}
