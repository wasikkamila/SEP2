package view;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Region;
import model.Room;
import viewmodel.RoomListViewModel;

public class RoomListViewController
{

  @FXML private TableView<Room>            roomTable;
  @FXML private TableColumn<Room, String>  colRoomNo;
  @FXML private TableColumn<Room, String>  colFloor;
  @FXML private TableColumn<Room, String>  colCapacity;
  @FXML private TableColumn<Room, String>  colTv;


  private Region             root;
  private ViewHandler        viewHandler;
  private RoomListViewModel  viewModel;


  public RoomListViewController() { }

  public void init(ViewHandler viewHandler, RoomListViewModel viewModel, Region root)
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
  }

  public void reset()
  {
    viewModel.loadRooms();
  }

  public Region getRoot()
  {
    return root;
  }

  @FXML
  private void bookButtonPressed()
  {
    Room selected = roomTable.getSelectionModel().getSelectedItem();
    if (selected == null)
      return;

    viewHandler.openView(ViewHandler.BOOK_ROOM_VIEW);
  }

  @FXML
  private void logoutButtonPressed()
  {
    viewHandler.openView(ViewHandler.LOGIN_VIEW);
  }

  @FXML
  private void myBookingsButtonPressed()
  {
    viewHandler.openView(ViewHandler.MY_BOOKINGS_VIEW);
  }
}
