package model;

/**
 * model.SingleRoom class representing a single room type
 *
 * @author Aditi
 * @version 2.0
 */

public class SingleRoom extends Room {

    public SingleRoom() {
        super(1, 200, 100);
    }

    public String getRoomType() {
        return "Single model.Room";
    }
}