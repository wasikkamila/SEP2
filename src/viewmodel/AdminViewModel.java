package viewmodel;

import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import model.Booking;
import model.Model;
import model.Room;

import java.time.LocalDate;

public class AdminViewModel
{
  private final Model model;
  private ListProperty rooms;
  private ListProperty bookings;

  public AdminViewModel(Model model)
  {
    this.model = model;
    this.rooms = new SimpleListProperty<>(FXCollections.observableArrayList());
    this.bookings = new SimpleListProperty<>(FXCollections.observableArrayList());
  }
  public void loadRoomsForDate(LocalDate date)
  {
    rooms.setAll(model.getAvailableRoom(date));
  }
  public void addRoom(Room room)
  {
    model.addRoom(room);
  }
  public void removeRoom(String roomNo)
  {
    model.removeRoom(roomNo);
  }

  public void loadAllBookings()
  {
    bookings.setAll(model.getAllBookings());
  }
  public ListProperty<Room> roomsProperty()
  {
    return rooms;
  }
  public ListProperty<Booking> bookingsProperty()
  {
    return bookings;
  }
}
