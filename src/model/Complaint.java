package model;

public class Complaint {
    private int id;
    private int userid;
    private String title;
    private String description;
    private String status;

    public Complaint(int id, int userid, String title, String description, String status) {
        this.id = id;
        this.userid = userid;
        this.title = title;
        this.description = description;
        this.status = status;
    }

    public int getId() { return id; }
    public int getUserId() { return userid; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        this.status = status;
    }

    public String toString() {
        return id + "," + userid + "," + title + "," + description + "," + status;
    }
}