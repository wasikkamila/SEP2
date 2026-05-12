package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import viewmodel.BookRoomViewModel;

public class BookRoomViewController
{

  @FXML private TextField dateField;
  @FXML private TextField startField;
  @FXML private TextField endField;
  @FXML private Label     errorLabel;

  private Region           root;
  private ViewHandler      viewHandler;
  private BookRoomViewModel viewModel;

  public BookRoomViewController() { }

  public void init(ViewHandler viewHandler, BookRoomViewModel viewModel, Region root)
  {
    this.viewHandler = viewHandler;
    this.viewModel   = viewModel;
    this.root        = root;

    dateField .textProperty().bindBidirectional(viewModel.getDateProperty());
    startField.textProperty().bindBidirectional(viewModel.getStartTimeProperty());
    endField  .textProperty().bindBidirectional(viewModel.getEndTimeProperty());
    errorLabel.textProperty().bind(viewModel.getErrorProperty());
  }

  public void reset()
  {
    viewModel.clear();
  }

  public Region getRoot()
  {
    return root;
  }

  @FXML
  private void confirmButtonPressed()
  {
    boolean success = viewModel.book();
    if (success)
    {
      viewHandler.openView(ViewHandler.MY_BOOKINGS_VIEW);
    }
  }

  @FXML
  private void cancelButtonPressed()
  {
    viewHandler.openView(ViewHandler.ROOM_LIST_VIEW);
  }
}
