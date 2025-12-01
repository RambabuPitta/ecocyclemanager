package com.rd.ecm.scrapsquare.model;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.rd.ecm.commonEnums.ScrapType;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "scrap_items")
@Data
public class ScrapItem {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ScrapType type;

    @Column(nullable = false)
    private Double weightKg;

    // Store image URLs as simple string list
    @ElementCollection
    @CollectionTable(
        name = "scrap_item_images",
        joinColumns = @JoinColumn(name = "scrap_item_id")
    )
    @Column(name = "image_url", nullable = false)
    private List<String> imageUrls;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pickup_request_id")
    @JsonIgnore
    @ToString.Exclude
    private PickupRequest pickupRequest;

	@Override
	public String toString() {
		return "ScrapItem [id=" + id + ", type=" + type + ", weightKg=" + weightKg + ", imageUrls=" + imageUrls
				+ ", pickupRequest=]";
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public ScrapType getType() {
		return type;
	}

	public void setType(ScrapType type) {
		this.type = type;
	}

	public Double getWeightKg() {
		return weightKg;
	}

	public void setWeightKg(Double weightKg) {
		this.weightKg = weightKg;
	}

	public List<String> getImageUrls() {
		return imageUrls;
	}

	public void setImageUrls(List<String> imageUrls) {
		this.imageUrls = imageUrls;
	}

	

    
    
    // getters/setters
}
