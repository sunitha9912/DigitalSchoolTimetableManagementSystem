
	package com.school.model;

	/**
	 * Model class representing a Timetable.
	 * Contains details about day, subject, teacher, and time.
	 */
	public class Timetable {
	    private int id;
	    private String day;
	    private String subject;
	    private String teacher;
	    private String time;

	    // Constructor to initialize all attributes
	    public Timetable(int id, String day, String subject, String teacher, String time) {
	        this.id = id;
	        this.day = day;
	        this.subject = subject;
	        this.teacher = teacher;
	        this.time = time;
	    }

	    // Getters and Setters
	    public int getId() { return id; }
	    public void setId(int id) { this.id = id; }

	    public String getDay() { return day; }
	    public void setDay(String day) { this.day = day; }

	    public String getSubject() { return subject; }
	    public void setSubject(String subject) { this.subject = subject; }

	    public String getTeacher() { return teacher; }
	    public void setTeacher(String teacher) { this.teacher = teacher; }

	    public String getTime() { return time; }
	    public void setTime(String time) { this.time = time; }

	    // Override toString() to print timetable details easily
	    @Override
	    public String toString() {
	        return "Timetable [id=" + id + ", day=" + day + ", subject=" + subject +
	                ", teacher=" + teacher + ", time=" + time + "]";
	    }
	}



