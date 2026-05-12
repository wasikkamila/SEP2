package model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Student extends User {

    private List<Booking> bookings = new ArrayList<>();

    public Student(int userId, String name, String email, String password) {
        super(userId, name, "STUDENT", email, password);
    }

    public Booking createBooking(Room room, LocalDate date, LocalTime start, LocalTime end) {
        Booking booking = new Booking(date, start, end, this, room);
        bookings.add(booking);
        return booking;
    }

    public List<Room> viewAvailableRooms(LocalDate date) {
        // To be connected to a room repository/service layer
        return new ArrayList<>();
    }

    public List<Booking> viewMyBookings() {
        return new ArrayList<>(bookings);
    }

    public void cancelBooking(Booking booking) {
        booking.cancel();
    }

    public void modifyBooking(Booking booking, LocalDate date, LocalTime start, LocalTime end) {
        booking.modify(date, start, end);
    }
}