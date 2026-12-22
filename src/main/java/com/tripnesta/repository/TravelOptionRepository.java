package com.tripnesta.repository;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tripnesta.entity.TravelOption;
import com.tripnesta.entity.Category;


@Repository
public interface TravelOptionRepository extends JpaRepository<TravelOption, UUID> {
	
	public List<TravelOption> findByCategory(Category category);
	
//	public Optional findById(UUID id);
	
}
