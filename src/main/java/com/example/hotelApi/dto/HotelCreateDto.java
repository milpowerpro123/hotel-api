package com.example.hotelApi.dto;

import com.example.hotelApi.entity.Address;
import com.example.hotelApi.entity.ArrivalTime;
import com.example.hotelApi.entity.Contacts;
import lombok.Data;

@Data
public class HotelCreateDto {
    private String name;
    private String description;
    private String brand;
    private Address address;
    private Contacts contacts;
    private ArrivalTime arrivalTime;
}