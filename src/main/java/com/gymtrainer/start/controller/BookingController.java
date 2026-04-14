package com.gymtrainer.start.controller;


import com.gymtrainer.start.model.Booking;
import com.gymtrainer.start.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingRepository repo;

    @PostMapping("/book")
    public Booking book(@RequestBody Booking booking)
    {
        booking.setStatus("BOOKED");
        return repo.save(booking);
    }
}
