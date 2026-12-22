package com.tripnesta.controller;

import java.awt.PageAttributes.MediaType;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.tripnesta.entity.Category;
import com.tripnesta.entity.TravelOption;
import com.tripnesta.service.TravelOptionService;


import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TravelOptionController {
	private final TravelOptionService travelOptionService;
	
//	@PostMapping("/addtraveloption")
//	public ResponseEntity<TravelOption> addTravelOption(@RequestBody TravelOption travelOption) {
//		TravelOption saved = travelOptionService.addTravelOption(travelOption);
//		return new ResponseEntity<>(saved,HttpStatus.CREATED);
//	}
	
	
	@PostMapping(value="/addtraveloption",consumes = org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<TravelOption> addTravelOption(@ModelAttribute TravelOption travelOption,@RequestParam("photo") MultipartFile photo) throws IOException {
		travelOption.setImage(photo.getBytes());
		travelOption.setImageType(photo.getContentType());
		TravelOption saved = travelOptionService.addTravelOption(travelOption);
		return new ResponseEntity<>(saved,HttpStatus.CREATED);
	}
	
	@GetMapping("/gettraveloptionsbycat")
	public ResponseEntity<List<TravelOption>> getTravelOptionsAll(@RequestParam Category category){
		return ResponseEntity.ok(travelOptionService.getAllTravelOptionByCategory(category));
	}
	
	@GetMapping("/gettraveloptionbyid")
	public ResponseEntity<Optional<TravelOption>> getTravelOptionById(@RequestParam UUID id){
		return ResponseEntity.ok(travelOptionService.getTravelOptionById(id));
	}
}
