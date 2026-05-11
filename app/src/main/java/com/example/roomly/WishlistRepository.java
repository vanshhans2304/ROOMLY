package com.example.roomly;

import java.util.ArrayList;
import java.util.List;

public class WishlistRepository {
    private static WishlistRepository instance;
    private final List<Room> wishlistRooms;

    private WishlistRepository() {
        wishlistRooms = new ArrayList<>();
    }

    public static synchronized WishlistRepository getInstance() {
        if (instance == null) {
            instance = new WishlistRepository();
        }
        return instance;
    }

    public void addToWishlist(Room room) {
        if (!isInWishlist(room)) {
            wishlistRooms.add(room);
        }
    }

    public void removeFromWishlist(Room room) {
        wishlistRooms.removeIf(r -> r.getName().equals(room.getName()));
    }

    public boolean isInWishlist(Room room) {
        for (Room r : wishlistRooms) {
            if (r.getName().equals(room.getName())) {
                return true;
            }
        }
        return false;
    }

    public List<Room> getWishlist() {
        return new ArrayList<>(wishlistRooms);
    }
}