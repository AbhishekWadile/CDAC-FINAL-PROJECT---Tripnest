package com.tripnesta.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.tripnesta.entity.Category;
import com.tripnesta.entity.TravelOption;

public interface TravelOptionService {
	TravelOption addTravelOption(TravelOption travelOption);
	List<TravelOption> getAllTravelOptionByCategory(Category category);
	Optional<TravelOption> getTravelOptionById(UUID id);
}
