
package com.example.ticketing.service;

import com.example.ticketing.model.Seat;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class SeatService {

    private final Map<Integer, Seat> seats = new HashMap<>();
    private final AtomicInteger totalBooked = new AtomicInteger(0);

    public synchronized void initialize() {
        seats.clear();
        totalBooked.set(0);
        for (int i = 1; i <= 100; i++) {
            seats.put(i, new Seat(i));
        }
    }

    public Collection<Seat> getSeats() {
        return seats.values();
    }

    public synchronized int book(List<Integer> seatIds) {
        for (Integer id : seatIds) {
            if (seats.get(id).isBooked()) {
                throw new RuntimeException("Seat already booked");
            }
        }

        int price = 0;
        int start = totalBooked.get();

        for (int i = 0; i < seatIds.size(); i++) {
            int pos = start + i + 1;
            if (pos <= 50) price += 50;
            else if (pos <= 80) price += 75;
            else price += 100;
        }

        for (Integer id : seatIds) {
            seats.get(id).setBooked(true);
        }

        totalBooked.addAndGet(seatIds.size());
        return price;
    }
}
