package com.example.roomly;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "Roomly.db";
    private static final int DATABASE_VERSION = 6;

    // Tables
    public static final String TABLE_USERS = "users";
    public static final String TABLE_BOOKINGS = "bookings";
    public static final String TABLE_ROOMS = "rooms";
    public static final String TABLE_PAYMENTS = "payments";

    // User Columns
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_FULL_NAME = "full_name";
    public static final String COLUMN_EMAIL = "email";
    public static final String COLUMN_PASSWORD = "password";
    public static final String COLUMN_DOB = "dob";
    public static final String COLUMN_PHONE = "phone";
    public static final String COLUMN_ROLE = "role";
    public static final String COLUMN_ADDRESS = "address";

    // Booking Columns
    public static final String COLUMN_B_ID = "id";
    public static final String COLUMN_B_ROOM_NAME = "room_name";
    public static final String COLUMN_B_PRICE = "price";
    public static final String COLUMN_B_CHECKIN = "check_in";
    public static final String COLUMN_B_CHECKOUT = "check_out";
    public static final String COLUMN_B_CUSTOMER = "customer_name";
    public static final String COLUMN_B_GUESTS = "guest_count";
    public static final String COLUMN_B_IMAGE = "image_url";

    // Room Columns
    public static final String COLUMN_R_ID = "id";
    public static final String COLUMN_R_NAME = "name";
    public static final String COLUMN_R_PRICE = "price";
    public static final String COLUMN_R_RATING = "rating";
    public static final String COLUMN_R_IMAGE = "image_url";

    // Payment Columns
    public static final String COLUMN_P_ID = "id";
    public static final String COLUMN_P_CUSTOMER = "customer_name";
    public static final String COLUMN_P_ROOM = "room_name";
    public static final String COLUMN_P_AMOUNT = "amount";
    public static final String COLUMN_P_DATE = "date";
    public static final String COLUMN_P_TIME = "time";
    public static final String COLUMN_P_STATUS = "status";

    private static final String CREATE_USERS_TABLE =
            "CREATE TABLE " + TABLE_USERS + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_FULL_NAME + " TEXT, " +
                    COLUMN_EMAIL + " TEXT UNIQUE, " +
                    COLUMN_PASSWORD + " TEXT, " +
                    COLUMN_DOB + " TEXT, " +
                    COLUMN_PHONE + " TEXT, " +
                    COLUMN_ROLE + " TEXT, " +
                    COLUMN_ADDRESS + " TEXT" +
                    ")";

    private static final String CREATE_BOOKINGS_TABLE =
            "CREATE TABLE " + TABLE_BOOKINGS + " (" +
                    COLUMN_B_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_B_ROOM_NAME + " TEXT, " +
                    COLUMN_B_PRICE + " TEXT, " +
                    COLUMN_B_CHECKIN + " TEXT, " +
                    COLUMN_B_CHECKOUT + " TEXT, " +
                    COLUMN_B_CUSTOMER + " TEXT, " +
                    COLUMN_B_GUESTS + " TEXT, " +
                    COLUMN_B_IMAGE + " TEXT" +
                    ")";

    private static final String CREATE_ROOMS_TABLE =
            "CREATE TABLE " + TABLE_ROOMS + " (" +
                    COLUMN_R_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_R_NAME + " TEXT, " +
                    COLUMN_R_PRICE + " TEXT, " +
                    COLUMN_R_RATING + " TEXT, " +
                    COLUMN_R_IMAGE + " TEXT" +
                    ")";

    private static final String CREATE_PAYMENTS_TABLE =
            "CREATE TABLE " + TABLE_PAYMENTS + " (" +
                    COLUMN_P_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_P_CUSTOMER + " TEXT, " +
                    COLUMN_P_ROOM + " TEXT, " +
                    COLUMN_P_AMOUNT + " TEXT, " +
                    COLUMN_P_DATE + " TEXT, " +
                    COLUMN_P_TIME + " TEXT, " +
                    COLUMN_P_STATUS + " TEXT" +
                    ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_USERS_TABLE);
        db.execSQL(CREATE_BOOKINGS_TABLE);
        db.execSQL(CREATE_ROOMS_TABLE);
        db.execSQL(CREATE_PAYMENTS_TABLE);
        
        insertDefaultAdmin(db);
        insertDefaultRooms(db);
        insertDefaultPayments(db);
    }

    private void insertDefaultAdmin(SQLiteDatabase db) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_FULL_NAME, "System Admin");
        values.put(COLUMN_EMAIL, "admin@roomly.com");
        values.put(COLUMN_PASSWORD, "admin123");
        values.put(COLUMN_ROLE, "admin");
        values.put(COLUMN_DOB, "01/01/1990");
        values.put(COLUMN_PHONE, "+1 234 567 890");
        values.put(COLUMN_ADDRESS, "123 Admin St, Tech City");
        db.insert(TABLE_USERS, null, values);
    }

    private void insertDefaultRooms(SQLiteDatabase db) {
        String[][] rooms = {
            {"Ocean View Deluxe", "₹1,250", "4.9", "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb?w=500&q=80"},
            {"Modern City Loft", "₹1,100", "4.6", "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?w=500&q=80"},
            {"Royal Presidential Suite", "₹2,700", "5.0", "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=500&q=80"}
        };
        for (String[] r : rooms) {
            ContentValues v = new ContentValues();
            v.put(COLUMN_R_NAME, r[0]);
            v.put(COLUMN_R_PRICE, r[1]);
            v.put(COLUMN_R_RATING, r[2]);
            v.put(COLUMN_R_IMAGE, r[3]);
            db.insert(TABLE_ROOMS, null, v);
        }
    }

    private void insertDefaultPayments(SQLiteDatabase db) {
        String[][] payments = {
            {"John Doe", "Ocean View Deluxe", "₹1,250", "20 Oct 2023", "10:30 AM", "Successfully"},
            {"Jane Smith", "Modern City Loft", "₹1,100", "21 Oct 2023", "02:15 PM", "Pending"},
            {"Mike Ross", "Royal Presidential Suite", "₹2,700", "22 Oct 2023", "09:00 AM", "Cancel"}
        };
        for (String[] p : payments) {
            ContentValues v = new ContentValues();
            v.put(COLUMN_P_CUSTOMER, p[0]);
            v.put(COLUMN_P_ROOM, p[1]);
            v.put(COLUMN_P_AMOUNT, p[2]);
            v.put(COLUMN_P_DATE, p[3]);
            v.put(COLUMN_P_TIME, p[4]);
            v.put(COLUMN_P_STATUS, p[5]);
            db.insert(TABLE_PAYMENTS, null, v);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < newVersion) {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKINGS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_ROOMS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_PAYMENTS);
            onCreate(db);
        }
    }

    // --- USER METHODS ---
    public boolean registerUser(String fullName, String email, String password, String dob, String phone, String role) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_FULL_NAME, fullName);
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_PASSWORD, password);
        values.put(COLUMN_DOB, dob);
        values.put(COLUMN_PHONE, phone);
        values.put(COLUMN_ROLE, role);
        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;
    }

    public boolean checkUser(String email, String password, String role) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COLUMN_ID}, 
                COLUMN_EMAIL + "=? AND " + COLUMN_PASSWORD + "=? AND " + COLUMN_ROLE + "=?",
                new String[]{email, password, role}, null, null, null);
        int count = cursor.getCount();
        cursor.close();
        return count > 0;
    }

    public Cursor getUserByEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_USERS, null, COLUMN_EMAIL + "=?", new String[]{email}, null, null, null);
    }

    public int getUserCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_USERS + " WHERE " + COLUMN_ROLE + "='user'", null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        return count;
    }

    // --- BOOKING METHODS ---
    public boolean addBooking(Booking b) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_B_ROOM_NAME, b.getRoomName());
        values.put(COLUMN_B_PRICE, b.getPrice());
        values.put(COLUMN_B_CHECKIN, b.getCheckInDate());
        values.put(COLUMN_B_CHECKOUT, b.getCheckOutDate());
        values.put(COLUMN_B_CUSTOMER, b.getCustomerName());
        values.put(COLUMN_B_GUESTS, b.getGuestCount());
        values.put(COLUMN_B_IMAGE, b.getImageUrl());
        long result = db.insert(TABLE_BOOKINGS, null, values);
        return result != -1;
    }

    public List<Booking> getAllBookings() {
        List<Booking> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_BOOKINGS + " ORDER BY id DESC", null);
        
        if (cursor.moveToFirst()) {
            do {
                Booking b = new Booking(
                    cursor.getInt(0), // id
                    cursor.getString(1), // room_name
                    cursor.getString(2), // price
                    cursor.getString(3), // check_in
                    cursor.getString(4), // check_out
                    cursor.getString(5), // customer_name
                    cursor.getString(6), // guest_count
                    cursor.getString(7)  // image_url
                );
                list.add(b);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public void deleteBooking(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_BOOKINGS, COLUMN_B_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    // --- PAYMENT METHODS ---
    public List<Payment> getAllPayments() {
        List<Payment> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PAYMENTS + " ORDER BY id DESC", null);
        if (cursor.moveToFirst()) {
            do {
                list.add(new Payment(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5),
                    cursor.getString(6)
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    // --- ROOM METHODS ---
    public List<Room> getAllRooms() {
        List<Room> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_ROOMS, null);
        if (cursor.moveToFirst()) {
            do {
                list.add(new Room(cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getString(4)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}
