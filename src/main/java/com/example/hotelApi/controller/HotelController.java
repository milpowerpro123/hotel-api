package com.example.hotelApi.controller;

import com.example.hotelApi.dto.HotelCreateDto;
import com.example.hotelApi.dto.HotelDetailDto;
import com.example.hotelApi.dto.HotelSummaryDto;
import com.example.hotelApi.entity.Hotel;
import com.example.hotelApi.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;

    @GetMapping("/hotels")
    public ResponseEntity<List<HotelSummaryDto>> getAllHotels() {
        List<Hotel> hotels = hotelService.getAllHotels();
        List<HotelSummaryDto> dtos = hotels.stream()
                .map(this::convertToSummaryDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/hotels/{id}")
    public ResponseEntity<HotelDetailDto> getHotelById(@PathVariable Long id) {
        Hotel hotel = hotelService.getHotelById(id);
        return ResponseEntity.ok(convertToDetailDto(hotel));
    }

    @GetMapping("/search")
    public ResponseEntity<List<HotelSummaryDto>> searchHotels(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String amenities) {

        List<Hotel> hotels = hotelService.searchHotels(name, brand, city, country, amenities);
        List<HotelSummaryDto> dtos = hotels.stream()
                .map(this::convertToSummaryDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping("/hotels")
    public ResponseEntity<HotelSummaryDto> createHotel(@RequestBody HotelCreateDto createDto) {
        Hotel hotel = convertToEntity(createDto);
        Hotel savedHotel = hotelService.createHotel(hotel);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(convertToSummaryDto(savedHotel));
    }

    @PostMapping("/hotels/{id}/amenities")
    public ResponseEntity<HotelDetailDto> addAmenities(
            @PathVariable Long id,
            @RequestBody List<String> amenities) {

        Hotel updatedHotel = hotelService.addAmenities(id, amenities);
        return ResponseEntity.ok(convertToDetailDto(updatedHotel));
    }

    @GetMapping("/histogram/{param}")
    public ResponseEntity<Map<String, Long>> getHistogram(@PathVariable String param) {
        Map<String, Long> histogram = hotelService.getHistogram(param);
        return ResponseEntity.ok(histogram);
    }

    private HotelSummaryDto convertToSummaryDto(Hotel hotel) {
        HotelSummaryDto dto = new HotelSummaryDto();
        dto.setId(hotel.getId());
        dto.setName(hotel.getName());
        dto.setDescription(hotel.getDescription());
        dto.setAddress(hotel.getFullAddress());
        dto.setPhone(hotel.getContacts() != null ? hotel.getContacts().getPhone() : null);
        return dto;
    }

    private HotelDetailDto convertToDetailDto(Hotel hotel) {
        HotelDetailDto dto = new HotelDetailDto();
        dto.setId(hotel.getId());
        dto.setName(hotel.getName());
        dto.setDescription(hotel.getDescription());
        dto.setBrand(hotel.getBrand());
        dto.setAddress(hotel.getAddress());
        dto.setContacts(hotel.getContacts());
        dto.setArrivalTime(hotel.getArrivalTime());
        dto.setAmenities(hotel.getAmenities());
        return dto;
    }

    private Hotel convertToEntity(HotelCreateDto dto) {
        Hotel hotel = new Hotel();
        hotel.setName(dto.getName());
        hotel.setDescription(dto.getDescription());
        hotel.setBrand(dto.getBrand());
        hotel.setAddress(dto.getAddress());
        hotel.setContacts(dto.getContacts());
        hotel.setArrivalTime(dto.getArrivalTime());
        return hotel;
    }
}