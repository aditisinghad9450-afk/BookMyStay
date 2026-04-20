package usecase;

import model.Reservation;
import service.RoomInventory;
import java.io.Serializable;
import java.util.List;

public class SystemState implements Serializable {

    RoomInventory inventory;
    List<Reservation> bookings;

    public SystemState(RoomInventory inventory, List<Reservation> bookings) {
        this.inventory = inventory;
        this.bookings = bookings;
    }
}