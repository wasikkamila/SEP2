package viewmodel;

import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import model.Model;
import model.Room;

import java.time.LocalDate;
import java.util.List;

public class RoomListViewModel
{
  private final ListProperty<Room> rooms;
  private final StringProperty error;

  private final Model model;

  public RoomListViewModel(Model model){
    this.model = model;
    this.rooms = new SimpleListProperty<>(FXCollections.observableArrayList());
    this.error = new SimpleStringProperty("");
  }


  public void loadRooms() {
    error.set("");
    try{
      List<Room> available = model.getAvailableRoom(LocalDate.now());
      rooms.setAll(available);
    }
    catch (Exception e) {
      error.set("Could not load rooms: " + e.getMessage());
    }
  }

  public ListProperty<Room> getRoomsProperty() {
    return rooms;
  }

  public StringProperty getErrorProperty() {
    return error;
  }
}
