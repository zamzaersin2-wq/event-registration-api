package kz.iitu.registration;

public class EventInfo {

    private int id;
    private String title;
    private String location;

    // No-arg constructor and setters are required so Spring can deserialize JSON
    public EventInfo() {
    }

    public EventInfo(int id, String title, String location) {
        this.id = id;
        this.title = title;
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
