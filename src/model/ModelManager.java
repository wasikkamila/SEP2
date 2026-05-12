package model;

import java.beans.PropertyChangeSupport;
import java.beans.PropertyChangeListener;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalTime;
import java.time.LocalDate;


public class ModelManager implements Model
{
  private final PropertyChangeSupport support;
  private final List<Room> rooms;
  private final List<Booking> bookings;
  private final List<User> users;

  public ModelManager(){
    this.support = new PropertyChangeSupport(this);
    this.rooms = new ArrayList<>();
    this.bookings = new ArrayList<>();
    this.users = new ArrayList<>();
  }


  @Override
  public User login(String name, String password)
  {
    for(User user : users)
    {
      if(user.getName().equals(name) && user.getPassword().equals(password))
        return user;
    }
    return null;
  }


  @Override
  public void addRoom(Room room){
    if (room==null) throw new IllegalArgumentException("Room cannot be null.");
    for (Room r : rooms){
      if (r.getRoomNo().equals(r.getRoomNo())){
        throw new IllegalStateException("A room with number " + room.getRoomNo() + " already exists.");
      }
    }
    rooms.add(room);
    support.firePropertyChange("roomAdded", null, room);
  }


  @Override
  public void removeRoom(String roomNo){
    Room toRemove = null;
    for(Room r : rooms){
      if (r.getRoomNo().equals(roomNo)){
        toRemove = r;
        break;
      }
    }
    if (toRemove == null) {
      throw new IllegalArgumentException("Room " + roomNo + " not found.");
    }
    rooms.remove(toRemove);
    support.firePropertyChange("roomRemoved", toRemove, null);
  }


  @Override
  public List<Room> getAvailableRoom(LocalDate date)
  {
    List<Room> available = new ArrayList<>(rooms);
    for (Booking booking : bookings)
    {
      if(booking.getStartTime().equals(date))
      {
        available.remove(booking.getRoom());
      }
    }
    return available;
  }


  @Override
  public Booking createBooking(Room room, LocalDate date, LocalTime start, LocalTime end, Student student) {
    if (room == null) throw new IllegalArgumentException("Room cannot be null.");
    if (date == null) throw new IllegalArgumentException("Date cannot be null.");
    if (start == null || end == null) throw new IllegalArgumentException("Start and end times cannot be null.");
    if (student == null) throw new IllegalArgumentException("Student cannot be null.");
    if (!start.isBefore(end)) throw new IllegalArgumentException("Start time must be before end time.");

    // Check room availability for the requested time slot
    for (Booking existing : bookings) {
      if (existing.getRoom().equals(room)
          && existing.getDate().equals(date)
          && !existing.getStatus().equalsIgnoreCase("cancelled")
          && timesOverlap(existing.getStartTime(), existing.getEndTime(), start, end)) {
        throw new IllegalStateException("Room " + room.getRoomNo() + " is already booked for that time slot.");
      }
    }

    // Booking auto-assigns its own ID via the static counter and registers itself on the Room
    Booking booking = new Booking(date, start, end, student, room);
    bookings.add(booking);
    support.firePropertyChange("bookingCreated", null, booking);
    return booking;
  }


  @Override
  public List<Booking> getBookingsForUser(User user){
    if (user == null) throw new IllegalArgumentException("User cannot be null.");
    List<Booking> result = new ArrayList<>();
    for (Booking booking : bookings){
      if(booking.getStudent().equals(user)){
        result.add(booking);
      }
    }
    return result;
  }


  @Override
  public void cancelBooking(Booking booking){
    if (booking == null) throw new IllegalArgumentException("Booking cannot be null.");
    if(!bookings.contains(booking)){
      throw new IllegalArgumentException("Booking not found.");
    }
    booking.cancel();
    support.firePropertyChange("bookingCancelled", booking, null);
  }


  @Override
  public List<Booking> getAllBookings(){
    return new ArrayList<>(bookings);
  }


  @Override
  public void addListener(PropertyChangeListener listener){
    support.addPropertyChangeListener(listener);
  }


  @Override
  public void removeListener(PropertyChangeListener listener){
    support.removePropertyChangeListener(listener);
  }

  private boolean timesOverlap(LocalTime start1, LocalTime end1,
      LocalTime start2, LocalTime end2) {
    return start1.isBefore(end2) && start2.isBefore(end1);
  }
}


