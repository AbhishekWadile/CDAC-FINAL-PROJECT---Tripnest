package com.tripnesta.dto;

import java.util.UUID;

import com.tripnesta.entity.Category;
import com.tripnesta.entity.TravelOptionEnum;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TravelOptionDTO {

    private TravelOptionEnum travelType;

    private Category category;

    private String name;

    private String desc;

    private String location;

    private Double price;

    private float rating;

    private String providerName;

    private String details;

}