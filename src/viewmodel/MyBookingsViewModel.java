package viewmodel;

import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import model.Booking;
import model.Model;
import model.User;

import java.time.LocalDate;
import java.time.LocalTime;

public class MyBookingsViewModel
{
  private Model model;
  private ListProperty<Booking> bookings;
  private User currentUser;

  public MyBookingsViewModel(Model model)
  {
    this.model = model;
    this.bookings = new SimpleListProperty<>(FXCollections.observableArrayList());
  }
  public void setCurrentUser(User user)
  {
    this.currentUser = user;
  }

  public void loadBookings()
  {
    if(currentUser != null)
    {
      bookings.setAll(model.getBookingsForUser(currentUser));
    }
  }
  public void cancelBooking(Booking booking)
  {
    LocalDate today = LocalDate.now();

    //booking in the past
    if(booking.getDate().isBefore(today))
    {
      System.out.println("Cannot cancel past bookings");
      return;
    }

    //booking today but already ended
    if(booking.getDate().isEqual(today) && booking.getEndTime().isBefore(LocalTime.now()))
    {
      System.out.println("Cannot cancel a booking that has already ended");
    }

    //otherwise user is allowed to cancel
    model.cancelBooking(booking);
    loadBookings();
  }
  public ListProperty<Booking> getBookingsProperty()
  {
    return bookings;
  }
}
