package com.example.demo.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.demo.dto.Hotel;

@RestController
@RequestMapping(path = "/api/v1/client/hotels")
public class ClientHotelController {

    private final WebClient webClient;

    public ClientHotelController(WebClient webClient) {
        this.webClient = webClient;
    }

    @GetMapping
    public ResponseEntity<List<Hotel>> getHotels() {
        List<Hotel> hotels = webClient.get()
                .uri("http://myspringapp:3035/api/v1/hotels")
                .retrieve()
                .bodyToFlux(Hotel.class)
                .collectList()
                .block();
        return ResponseEntity.ok(hotels);
    }

    @PostMapping
    public ResponseEntity<Hotel> saveHotel(@RequestBody Hotel hotel) {
        Hotel savedHotel = webClient.post()
                .uri("http://myspringapp:3035/api/v1/hotels")
                .bodyValue(hotel)
                .retrieve()
                .bodyToMono(Hotel.class)
                .block();
        return ResponseEntity.status(201).body(savedHotel);
    }
}