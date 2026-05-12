package view;

import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import viewmodel.ViewModelFactory;

import java.io.IOException;

public class ViewHandler
{
  public static final String LOGIN_VIEW        = "LoginView";
  public static final String ROOM_LIST_VIEW    = "RoomListView";
  public static final String BOOK_ROOM_VIEW    = "BookRoomView";
  public static final String MY_BOOKINGS_VIEW  = "MyBookingsView";
  public static final String ADMIN_VIEW        = "AdminView";

  private Stage            primaryStage;
  private Scene            currentScene;
  private ViewModelFactory viewModelFactory;

  // ── cached controller references ──────────────────────────────────────────

  private LoginViewController       loginViewController;
  private RoomListViewController    roomListViewController;
  private BookRoomViewController    bookRoomViewController;
  private MyBookingsViewController  myBookingsViewController;
  private AdminViewController       adminViewController;

  // ──────────────────────────────────────────────────────────────────────────

  public ViewHandler(ViewModelFactory viewModelFactory)
  {
    this.viewModelFactory = viewModelFactory;
  }

  public void start(Stage stage) throws IOException
  {
    this.primaryStage = stage;
    // Reuse a single Scene; we only swap the root Region.
    this.currentScene = new Scene(new Region());
    openView(LOGIN_VIEW);
  }


  public void openView(String id)
  {
    Region root = switch (id)
    {
      case LOGIN_VIEW       -> getLoginView();
      case ROOM_LIST_VIEW   -> getRoomListView();
      case BOOK_ROOM_VIEW   -> getBookRoomView();
      case MY_BOOKINGS_VIEW -> getMyBookingsView();
      case ADMIN_VIEW       -> getAdminView();
      default -> throw new IllegalArgumentException("Unknown view id: " + id);
    };

    currentScene.setRoot(root);

    String title = switch (id)
    {
      case LOGIN_VIEW       -> "Study Room System – Login";
      case ROOM_LIST_VIEW   -> "Study Room System – Available Rooms";
      case BOOK_ROOM_VIEW   -> "Study Room System – Book a Room";
      case MY_BOOKINGS_VIEW -> "Study Room System – My Bookings";
      case ADMIN_VIEW       -> "Study Room System – Admin Panel";
      default               -> "Study Room System";
    };

    primaryStage.setTitle(title);
    primaryStage.setScene(currentScene);
    primaryStage.sizeToScene();
    primaryStage.show();
  }

  public void closeView()
  {
    primaryStage.hide();
  }

  private Region getLoginView()
  {
    if (loginViewController == null)
    {
      loginViewController = new LoginViewController();
      loginViewController.init(
          this,
          viewModelFactory.getLoginViewModel(),
          FxmlLoader.load("LoginView.fxml")
      );
    }
    loginViewController.reset();
    return loginViewController.getRoot();
  }

  private Region getRoomListView()
  {
    if (roomListViewController == null)
    {
      roomListViewController = new RoomListViewController();
      roomListViewController.init(
          this,
          viewModelFactory.getRoomListViewModel(),
          FxmlLoader.load("RoomListView.fxml")
      );
    }
    roomListViewController.reset();
    return roomListViewController.getRoot();
  }

  private Region getBookRoomView()
  {
    if (bookRoomViewController == null)
    {
      bookRoomViewController = new BookRoomViewController();
      bookRoomViewController.init(
          this,
          viewModelFactory.getBookRoomViewModel(),
          FxmlLoader.load("BookRoomView.fxml")
      );
    }
    bookRoomViewController.reset();
    return bookRoomViewController.getRoot();
  }

  private Region getMyBookingsView()
  {
    if (myBookingsViewController == null)
    {
      myBookingsViewController = new MyBookingsViewController();
      myBookingsViewController.init(
          this,
          viewModelFactory.getMyBookingsViewModel(),
          FxmlLoader.load("MyBookingsView.fxml")
      );
    }
    myBookingsViewController.reset();
    return myBookingsViewController.getRoot();
  }

  private Region getAdminView()
  {
    if (adminViewController == null)
    {
      adminViewController = new AdminViewController();
      adminViewController.init(
          this,
          viewModelFactory.getAdminViewModel(),
          FxmlLoader.load("AdminView.fxml")
      );
    }
    adminViewController.reset();
    return adminViewController.getRoot();
  }
}
