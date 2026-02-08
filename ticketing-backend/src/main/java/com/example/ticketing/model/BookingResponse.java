
package com.example.ticketing.model;

public class BookingResponse {
    private String userName;
    private int totalPrice;

    public BookingResponse(String userName, int totalPrice) {
        this.userName = userName;
        this.totalPrice = totalPrice;
    }

    public String getUserName() { return userName; }
    public int getTotalPrice() { return totalPrice; }
}
