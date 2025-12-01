package com.rd.ecm.scrapsquare.dto;
import java.util.List;

import com.rd.ecm.commonEnums.ScrapType;


public class ScrapItemDto {

    private ScrapType type;
    private Double weightKg;
    private List<String> imageUrls;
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
	@Override
	public String toString() {
		return "ScrapItemDto [type=" + type + ", weightKg=" + weightKg + ", imageUrls=" + imageUrls + "]";
	}

    
    
    // getters/setters
}
