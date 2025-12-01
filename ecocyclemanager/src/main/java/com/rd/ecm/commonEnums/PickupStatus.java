package com.rd.ecm.commonEnums;

public enum PickupStatus {
	PENDING, // User created, waiting for admin
	ACCEPTED, // Admin accepted
	SCHEDULED, // Confirmed with schedule
	COMPLETED, // Pickup done
	REJECTED // Admin rejected
	, CONFIRMED, CANCELLED
}
