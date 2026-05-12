package view;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Region;
import model.Booking;
import viewmodel.MyBookingsViewModel;

public class MyBookingsViewController
{

  @FXML private TableView<Booking>            bookingsTable;
  @FXML private TableColumn<Booking, String>  colBookingId;
  @FXML private TableColumn<Booking, String>  colDate;
  @FXML private TableColumn<Booking, String>  colStart;
  @FXML private TableColumn<Booking, String>  colEnd;
  @FXML private TableColumn<Booking, String>  colStatus;


  private Region               root;
  private ViewHandler          viewHandler;
  private MyBookingsViewModel  viewModel;


  public MyBookingsViewController() { }

  public void init(ViewHandler viewHandler, MyBookingsViewModel viewModel, Region root)
  {
    this.viewHandler = viewHandler;
    this.viewModel   = viewModel;
    this.root        = root;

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
    viewModel.loadBookings();
  }

  public Region getRoot()
  {
    return root;
  }

  @FXML
  private void cancelButtonPressed()
  {
    Booking selected = bookingsTable.getSelectionModel().getSelectedItem();
    if (selected == null)
      return;

    viewModel.cancelBooking(selected);
  }

  @FXML
  private void backButtonPressed()
  {
    viewHandler.openView(ViewHandler.ROOM_LIST_VIEW);
  }
}
