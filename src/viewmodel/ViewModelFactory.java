package viewmodel;

import model.Model;

public class ViewModelFactory
{
  private final Model model;

  private LoginViewModel loginViewModel;
  private RoomListViewModel roomListViewModel;
  private BookRoomViewModel bookRoomViewModel;
  private MyBookingsViewModel myBookingsViewModel;
  private AdminViewModel adminViewModel;

  public ViewModelFactory(Model model) {
    if(model == null) throw new IllegalArgumentException("Model must not be a null");
    this.model = model;
  }

  public LoginViewModel getLoginViewModel() {
    if (loginViewModel == null) {
      loginViewModel = new LoginViewModel(model);
    }
    return loginViewModel;
  }

  public RoomListViewModel getRoomListViewModel() {
    if (roomListViewModel == null) {
      roomListViewModel = new RoomListViewModel(model);
    }
    return roomListViewModel;
  }

  public BookRoomViewModel getBookRoomViewModel() {
    if (bookRoomViewModel == null) {
      bookRoomViewModel = new BookRoomViewModel(model);
    }
    return bookRoomViewModel;
  }

  public MyBookingsViewModel getMyBookingsViewModel() {
    if (myBookingsViewModel == null) {
      myBookingsViewModel = new MyBookingsViewModel(model);
    }
    return myBookingsViewModel;
  }

  public AdminViewModel getAdminViewModel() {
    if (adminViewModel == null) {
      adminViewModel = new AdminViewModel(model);
    }
    return adminViewModel;
  }

}
