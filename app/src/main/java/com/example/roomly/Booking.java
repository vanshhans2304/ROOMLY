package com.example.roomly;

public class Booking {
    private int id;
    private String roomName;
    private String price;
    private String checkInDate;
    private String checkOutDate;
    private String customerName;
    private String guestCount;
    private String imageUrl;

    public Booking(int id, String roomName, String price, String checkInDate, String checkOutDate, String customerName, String guestCount, String imageUrl) {
        this.id = id;
        this.roomName = roomName;
        this.price = price;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.customerName = customerName;
        this.guestCount = guestCount;
        this.imageUrl = imageUrl;
    }

    public Booking(String roomName, String price, String checkInDate, String checkOutDate, String customerName, String guestCount, String imageUrl) {
        this.roomName = roomName;
        this.price = price;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.customerName = customerName;
        this.guestCount = guestCount;
        this.imageUrl = imageUrl;
    }

    public int getId() { return id; }
    public String getRoomName() { return roomName; }
    public String getPrice() { return price; }
    public String getCheckInDate() { return checkInDate; }
    public String getCheckOutDate() { return checkOutDate; }
    public String getCustomerName() { return customerName; }
    public String getGuestCount() { return guestCount; }
    public String getImageUrl() { return imageUrl; }
}
