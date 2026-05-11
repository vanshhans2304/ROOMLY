package com.example.roomly;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Room {
    private String name;
    private String price;
    private String rating;
    private String imageUrl;
    private List<String> detailImages;

    public Room(String name, String price, String rating, String imageUrl) {
        this(name, price, rating, imageUrl, new ArrayList<>());
    }

    public Room(String name, String price, String rating, String imageUrl, List<String> detailImages) {
        this.name = name;
        this.price = price;
        this.rating = rating;
        this.imageUrl = imageUrl;
        this.detailImages = detailImages;
    }

    public String getName() { return name; }
    public String getPrice() { return price; }
    public String getRating() { return rating; }
    public String getImageUrl() { return imageUrl; }
    
    public List<String> getDetailImages() {
        if (detailImages == null || detailImages.isEmpty()) {
            return Collections.singletonList(imageUrl);
        }
        return detailImages;
    }
}
