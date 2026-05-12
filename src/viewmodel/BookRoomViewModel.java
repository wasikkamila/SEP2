package viewmodel;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import model.Booking;
import model.Model;
import model.Room;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class BookRoomViewModel
{
  private final StringProperty date;
  private final StringProperty startTime;
  private final StringProperty endTime;
  private final StringProperty error;

  private final Model model;

  private Room selectedRoom;

  public BookRoomViewModel(Model model) {
    this.model = model;
    this.date = new SimpleStringProperty("");
    this.startTime = new SimpleStringProperty("");
    this.endTime = new SimpleStringProperty("");
    this.error = new SimpleStringProperty("");
  }

  public void setSelectedRoom(Room room) {
    this.selectedRoom = room;
  }

  public Room getSelectedRoom() {
    return selectedRoom;
  }

  public boolean book() {
    error.set("");

    if (selectedRoom == null) {
      error.set("No room selected. ");
      return  false;
    }

    LocalDate parsedDate = null;
    LocalTime parsedStart;
    LocalTime parsedEnd;

    try {
      parsedStart = LocalTime.parse(startTime.get());
    }catch(DateTimeParseException e) {
      error.set("Start time must be in the format HH:MM.");
      return false;
    }

    try {
      parsedEnd = LocalTime.parse(endTime.get());
    } catch (DateTimeParseException e) {
      error.set("End time must be in the format HH:MM.");
      return false;
    }

    if (!parsedEnd.isAfter(parsedStart)) {
      error.set("End time must be after start time.");
      return false;
    }

    try {
      Booking booking = model.createBooking(selectedRoom, parsedDate, parsedStart, parsedEnd);
      return booking != null;
    } catch (IllegalArgumentException e) {
      error.set(e.getMessage());
      return false;
    }
  }

  public void clear() {
    date.set("");
    startTime.set("");
    endTime.set("");
    error.set("");
    selectedRoom = null;
  }

  public StringProperty getDateProperty() {
    return date;
  }

  public StringProperty getStartTimeProperty() {
    return startTime;
  }

  public StringProperty getEndTimeProperty() {
    return endTime;
  }

  public StringProperty getErrorProperty() {
    return error;
  }
}
