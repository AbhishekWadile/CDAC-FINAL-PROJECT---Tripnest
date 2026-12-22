package com.tripnesta.entity;

import lombok.Getter;

@Getter
public enum TravelOptionEnum {
	HOTEL(1),TRAIN(2),CARS(3),FOOD(4);
	private final int id;
	
	TravelOptionEnum(int id) {
		// TODO Auto-generated constructor stub
		this.id=id;
	}
}
