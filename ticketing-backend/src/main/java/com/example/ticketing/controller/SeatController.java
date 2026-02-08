
package com.example.ticketing.controller;

import com.example.ticketing.model.*;
import com.example.ticketing.service.SeatService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class SeatController {

    private final SeatService service;

    public SeatController(SeatService service) {
        this.service = service;
    }

    @PostMapping("/initialize")
    public void init() {
        service.initialize();
    }

    @GetMapping("/seats")
    public Collection<Seat> seats() {
        return service.getSeats();
    }

    @PostMapping("/book")
    public BookingResponse book(@RequestBody BookingRequest req) {
        int price = service.book(req.getSeatIds());
        return new BookingResponse(req.getUserName(), price);
    }
}
