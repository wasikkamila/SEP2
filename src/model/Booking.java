package model;

import model.Student;

import java.time.LocalDate;
import java.time.LocalTime;

public class Booking {

    private static int idCounter = 1;

    private int bookingId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private String status;
    private Student student;
    private Room room;

    public Booking(LocalDate date, LocalTime startTime, LocalTime endTime, Student student, Room room) {
        this.bookingId = idCounter++;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = "CONFIRMED";
        this.student = student;
        this.room = room;
        room.addBooking(this);
    }

    public int getBookingId() {
        return bookingId;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public String getStatus() {
        return status;
    }

    public Student getStudent() {
        return student;
    }

    public Room getRoom() {
        return room;
    }

    public void cancel() {
        this.status = "CANCELLED";
    }

    public void modify(LocalDate date, LocalTime startTime, LocalTime endTime) {
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = "MODIFIED";
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", date=" + date +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", status='" + status + '\'' +
                ", student=" + student.getName() +
                ", room=" + room.getRoomNo() +
                '}';
    }
}