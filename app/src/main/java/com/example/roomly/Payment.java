package com.example.roomly;

public class Payment {
    private int id;
    private String customerName;
    private String roomName;
    private String amount;
    private String date;
    private String time;
    private String status;

    public Payment(int id, String customerName, String roomName, String amount, String date, String time, String status) {
        this.id = id;
        this.customerName = customerName;
        this.roomName = roomName;
        this.amount = amount;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    public Payment(String customerName, String roomName, String amount, String date, String time, String status) {
        this.customerName = customerName;
        this.roomName = roomName;
        this.amount = amount;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    public int getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getRoomName() { return roomName; }
    public String getAmount() { return amount; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getStatus() { return status; }
}
