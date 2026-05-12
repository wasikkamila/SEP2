package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import viewmodel.LoginViewModel;

public class LoginViewController
{

  @FXML private TextField     nameField;
  @FXML private PasswordField passwordField;
  @FXML private Label         errorLabel;


  private Region         root;
  private ViewHandler    viewHandler;
  private LoginViewModel viewModel;


  public LoginViewController() { }


  public void init(ViewHandler viewHandler, LoginViewModel viewModel, Region root)
  {
    this.viewHandler = viewHandler;
    this.viewModel   = viewModel;
    this.root        = root;

    nameField.textProperty().bindBidirectional(viewModel.getNameProperty());
    passwordField.textProperty().bindBidirectional(viewModel.getPasswordProperty());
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
  private void loginButtonPressed()
  {
    boolean success = viewModel.login();
    if (success)
    {
      viewHandler.openView(ViewHandler.ROOM_LIST_VIEW);
    }
  }
}
