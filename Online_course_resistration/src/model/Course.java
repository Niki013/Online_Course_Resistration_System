package model;

public class Course {

    private int id;
    private String courseName;
    private String description;
    private String duration;

    public Course() {}

    public Course(int id, String courseName, String description, String duration) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.duration = duration;
    }

    public int getId() { return id; }
    public String getCourseName() { return courseName; }
    public String getDescription() { return description; }
    public String getDuration() { return duration; }

    public void setId(int id) { this.id = id; }
    public void setCourseName(String name) { this.courseName = name; }
    public void setDescription(String desc) { this.description = desc; }
    public void setDuration(String dur) { this.duration = dur; }

    public String toString() {
        return id + " | " + courseName + " | " + duration;
    }
}