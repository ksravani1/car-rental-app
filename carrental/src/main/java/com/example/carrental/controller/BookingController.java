package com.example.carrental.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.carrental.entity.Booking;
import com.example.carrental.repository.BookingRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins="http://localhost:5173")
@RequiredArgsConstructor
public class BookingController {

private final BookingRepository repo;

@PostMapping
public Booking createBooking(@RequestBody Booking booking){

return repo.save(booking);

}

@GetMapping("/user/{id}")
public List<Booking> getUserBookings(@PathVariable Long id){

return repo.findByUserId(id);

}

}
