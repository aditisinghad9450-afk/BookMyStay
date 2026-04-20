package model;

/**
 * model.SuiteRoom class representing a suite room type
 *
 * @author Aditi
 * @version 2.0
 */

public class SuiteRoom extends Room {

    public SuiteRoom() {
        super(3, 500, 350);
    }

    public String getRoomType() {
        return "Suite model.Room";
    }
}