package model;

/**
 * model.DoubleRoom class representing a double room type
 *
 * @author Aditi
 * @version 2.0
 */

public class DoubleRoom extends Room {

    public DoubleRoom() {
        super(2, 350, 180);
    }

    public String getRoomType() {
        return "Double model.Room";
    }
}