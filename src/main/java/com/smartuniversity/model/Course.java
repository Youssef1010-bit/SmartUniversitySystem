package com.smartuniversity.model;

public class Course {

    private int courseId;
    private String name;
    private String description;
    private int capacity;
    private Integer instructorId;
    private String schedule;

    public Course(int courseId, String name, String description,
                  int capacity, Integer instructorId, String schedule) {

        this.courseId = courseId;
        this.name = name;
        this.description = description;
        this.capacity = capacity;
        this.instructorId = instructorId;
        this.schedule = schedule;
    }


    public int getCourseId() {
        return courseId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public Integer getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(Integer instructorId) {
        this.instructorId = instructorId;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

}
