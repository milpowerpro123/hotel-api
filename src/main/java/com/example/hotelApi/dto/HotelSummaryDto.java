package com.example.hotelApi.dto;

import lombok.Data;

@Data
public class HotelSummaryDto {
    private Long id;
    private String name;
    private String description;
    private String address;
    private String phone;
}