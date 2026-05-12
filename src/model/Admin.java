package model;

import java.util.ArrayList;
import java.util.List;

public class Admin extends User {

    public Admin(int userId, String name, String email, String password) {
        super(userId, name, "ADMIN", email, password);
    }

    public void addRoom(Room room) {
        // To be connected to a room repository/service layer
    }

    public void updateRoom(Room room) {
        // To be connected to a room repository/service layer
    }

    public void removeRoom(int roomId) {
        // To be connected to a room repository/service layer
    }

    public List<Booking> viewAllBookings() {
        // To be connected to a booking repository/service layer
        return new ArrayList<>();
    }
}