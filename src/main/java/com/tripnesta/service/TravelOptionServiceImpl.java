package com.tripnesta.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.tripnesta.entity.Category;
import com.tripnesta.entity.TravelOption;
import com.tripnesta.repository.TravelOptionRepository;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TravelOptionServiceImpl implements TravelOptionService {
	
	private final TravelOptionRepository travelOptionRepository;
	@Override
	public TravelOption addTravelOption(TravelOption travelOption) {
		// TODO Auto-generated method stub
		return travelOptionRepository.save(travelOption);
	}
	@Override
	public List<TravelOption> getAllTravelOptionByCategory(Category category) {
		// TODO Auto-generated method stub
		return travelOptionRepository.findByCategory(category);
	}
	@Override
	public Optional<TravelOption> getTravelOptionById(UUID id) {
		// TODO Auto-generated method stub
		return travelOptionRepository.findById(id);
	}

}
