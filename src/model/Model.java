package model;

import java.beans.PropertyChangeListener;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface Model
{
  User login(String name, String password);
  void addRoom(Room room);
  void removeRoom(String roomNo);
  List<Room> getAvailableRoom(LocalDate date);
  Booking createBooking(Room room, LocalDate date, LocalTime start, LocalTime end, Student student);
  List<Booking> getBookingsForUser(User user);
  void cancelBooking(Booking booking);
  List<Booking> getAllBookings();
  void addListener(PropertyChangeListener listener);
  void removeListener(PropertyChangeListener listener);
}
