package model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Room {

    private String roomNo;
    private int floor;
    private int capacity;
    private boolean tv;

    private List<Booking> bookings = new ArrayList<>();

    public Room(String roomNo, int floor, int capacity, boolean tv) {
        this.roomNo = roomNo;
        this.floor = floor;
        this.capacity = capacity;
        this.tv = tv;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public int getFloor() {
        return floor;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean hasTv() {
        return tv;
    }

    public List<Booking> getBookings() {
        return new ArrayList<>(bookings);
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public boolean isAvailable(LocalDate date, LocalTime start, LocalTime end) {
        for (Booking booking : bookings) {
            if (booking.getDate().equals(date)
                    && !booking.getStatus().equals("CANCELLED")
                    && start.isBefore(booking.getEndTime())
                    && end.isAfter(booking.getStartTime())) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return "Room{" +
                "roomNo='" + roomNo + '\'' +
                ", floor=" + floor +
                ", capacity=" + capacity +
                ", tv=" + tv +
                '}';
    }
}