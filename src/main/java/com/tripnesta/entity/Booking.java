package com.tripnesta.entity;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "booking")
@NoArgsConstructor
@Getter
@Setter
public class Booking {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID bookingId;
	
	@ManyToOne
	@JoinColumn(name = "trip_item_id")
	private TripItem tripitem;
	
	@Column(name = "booking_ref",unique = true)
	private String bookingRef;
	
	@Column(name = "booking_date")
	private LocalDate bookingDate;
	
	@Column(name = "amount")
	private Double amount;
	
	@Column(name = "booking_status")
	@Enumerated(EnumType.STRING)
	private BookingStatus bookingStatus;
	
	
	
}
