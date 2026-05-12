package view;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import model.Booking;
import model.Room;
import viewmodel.AdminViewModel;

public class AdminViewController
{
  @FXML private TableView<Room>            roomTable;
  @FXML private TableColumn<Room, String>  colRoomNo;
  @FXML private TableColumn<Room, String>  colFloor;
  @FXML private TableColumn<Room, String>  colCapacity;
  @FXML private TableColumn<Room, String>  colTv;

  @FXML private TableView<Booking>            bookingsTable;
  @FXML private TableColumn<Booking, String>  colBookingId;
  @FXML private TableColumn<Booking, String>  colDate;
  @FXML private TableColumn<Booking, String>  colStart;
  @FXML private TableColumn<Booking, String>  colEnd;
  @FXML private TableColumn<Booking, String>  colStatus;

  @FXML private TextField addRoomNoField;
  @FXML private TextField addFloorField;
  @FXML private TextField addCapacityField;

  private Region         root;
  private ViewHandler    viewHandler;
  private AdminViewModel viewModel;


  public AdminViewController() { }

  public void init(ViewHandler viewHandler, AdminViewModel viewModel, Region root)
  {
    this.viewHandler = viewHandler;
    this.viewModel   = viewModel;
    this.root        = root;

    colRoomNo  .setCellValueFactory(cd ->
        new SimpleStringProperty(cd.getValue().getRoomNo()));
    colFloor   .setCellValueFactory(cd ->
        new SimpleStringProperty(String.valueOf(cd.getValue().getFloor())));
    colCapacity.setCellValueFactory(cd ->
        new SimpleStringProperty(String.valueOf(cd.getValue().getCapacity())));
    colTv      .setCellValueFactory(cd ->
        new SimpleStringProperty(cd.getValue().hasTv() ? "Yes" : "No"));

    roomTable.itemsProperty().bind(viewModel.getRoomsProperty());

    colBookingId.setCellValueFactory(cd ->
        new SimpleStringProperty(String.valueOf(cd.getValue().getBookingId())));
    colDate     .setCellValueFactory(cd ->
        new SimpleStringProperty(cd.getValue().getDate().toString()));
    colStart    .setCellValueFactory(cd ->
        new SimpleStringProperty(cd.getValue().getStartTime().toString()));
    colEnd      .setCellValueFactory(cd ->
        new SimpleStringProperty(cd.getValue().getEndTime().toString()));
    colStatus   .setCellValueFactory(cd ->
        new SimpleStringProperty(cd.getValue().getStatus()));

    bookingsTable.itemsProperty().bind(viewModel.getBookingsProperty());
  }

  public void reset()
  {
    viewModel.loadRooms();
    viewModel.loadAllBookings();
  }

  public Region getRoot()
  {
    return root;
  }

  @FXML
  private void addRoomButtonPressed()
  {
    String roomNo = addRoomNoField.getText().trim();
    if (roomNo.isEmpty()) return;

    int floor    = parseIntOrDefault(addFloorField.getText(), 0);
    int capacity = parseIntOrDefault(addCapacityField.getText(), 0);

    Room newRoom = new Room(roomNo, floor, capacity, false);
    viewModel.addRoom(newRoom);

    addRoomNoField  .clear();
    addFloorField   .clear();
    addCapacityField.clear();
  }

  @FXML
  private void removeRoomButtonPressed()
  {
    Room selected = roomTable.getSelectionModel().getSelectedItem();
    if (selected == null) return;

    viewModel.removeRoom(selected.getRoomNo());
  }

  @FXML
  private void backButtonPressed()
  {
    viewHandler.openView(ViewHandler.ROOM_LIST_VIEW);
  }


  private int parseIntOrDefault(String text, int defaultValue)
  {
    try { return Integer.parseInt(text.trim()); }
    catch (NumberFormatException e) { return defaultValue; }
  }
}
