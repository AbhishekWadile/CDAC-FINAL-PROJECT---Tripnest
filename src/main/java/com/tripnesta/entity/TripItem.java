package com.tripnesta.entity;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "trip_item")
@NoArgsConstructor
@Getter
@Setter
public class TripItem {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID tripItemId;
	
	
	// Here arpit you need to create trip entity and add that tripId and trip class here instead of Long
	@ManyToOne
	@JoinColumn(name = "trip_id",unique = true)
	private Trip tripId;
	
	@ManyToOne
	@JoinColumn(name = "option_id")
	private TravelOption travelOption;
	
	@Column(name = "planned_date",length = 20)
	private LocalDate plannedDate;
	
	@Column(name = "quantity",length=30)
	private Long quantity;
	
	@Column(name = "estimated_price",length=30)
	private Double price;
	
	@Column(name = "notes",length = 30)
	private String notes;
	
}
