package viewmodel;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import model.Model;
import model.User;

public class LoginViewModel {

  private final StringProperty email;
  private final StringProperty password;
  private final StringProperty error;

  private final Model model;

  public LoginViewModel(Model model) {

    this.model = model;

    email = new SimpleStringProperty("");
    password = new SimpleStringProperty("");
    error = new SimpleStringProperty("");
  }

  public boolean login() {

    error.set("");

    try {

      User user = model.login(
          email.get(),
          password.get()
      );

      if(user == null) {
        error.set("Invalid email or password");
        return false;
      }

      return true;

    } catch(Exception e) {

      error.set("Login failed: " + e.getMessage());
      return false;
    }
  }

  public void clear() {
    email.set("");
    password.set("");
    error.set("");
  }

  public StringProperty emailProperty() {
    return email;
  }

  public StringProperty passwordProperty() {
    return password;
  }

  public StringProperty errorProperty() {
    return error;
  }
}