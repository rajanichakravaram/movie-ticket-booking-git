
package com.example.ticketing.model;

public class Seat {
    private int seatId;
    private boolean booked;

    public Seat(int seatId) {
        this.seatId = seatId;
        this.booked = false;
    }

    public int getSeatId() { return seatId; }
    public boolean isBooked() { return booked; }
    public void setBooked(boolean booked) { this.booked = booked; }
}
