package com.example.hotelApi.service;

import com.example.hotelApi.entity.Hotel;
import com.example.hotelApi.Repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository hotelRepository;

    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    public Hotel getHotelById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found with id: " + id));
    }

    public List<Hotel> searchHotels(String name, String brand, String city,
                                    String country, String amenity) {
        return hotelRepository.searchHotels(name, brand, city, country, amenity);
    }

    @Transactional
    public Hotel createHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    @Transactional
    public Hotel addAmenities(Long id, List<String> amenities) {
        Hotel hotel = getHotelById(id);
        hotel.getAmenities().addAll(amenities);
        return hotelRepository.save(hotel);
    }

    public Map<String, Long> getHistogram(String param) {
        List<Object[]> results;

        switch (param.toLowerCase()) {
            case "brand":
                results = hotelRepository.countByBrand();
                break;
            case "city":
                results = hotelRepository.countByCity();
                break;
            case "country":
                results = hotelRepository.countByCountry();
                break;
            case "amenities":
                results = hotelRepository.countByAmenities();
                break;
            default:
                throw new RuntimeException("Invalid histogram parameter: " + param);
        }

        return results.stream()
                .collect(Collectors.toMap(
                        arr -> (String) arr[0],
                        arr -> (Long) arr[1],
                        (v1, v2) -> v1,
                        HashMap::new
                ));
    }
}