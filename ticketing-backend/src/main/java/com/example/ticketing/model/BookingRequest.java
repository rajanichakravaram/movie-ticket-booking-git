
package com.example.ticketing.model;

import java.util.List;

public class BookingRequest {
    private String userName;
    private List<Integer> seatIds;

    public String getUserName() { return userName; }
    public List<Integer> getSeatIds() { return seatIds; }
}
