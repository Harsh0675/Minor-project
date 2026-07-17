package com.college.sms;

import java.io.Serializable;

/**
 * Model class representing a single Student record.
 */
public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;         // Unique roll number / student ID
    private String name;
    private String course;
    private int year;          // Year of study (1-4)
    private String email;
    private String phone;

    public Student(String id, String name, String course, int year, String email, String phone) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.year = year;
        this.email = email;
        this.phone = phone;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    /**
     * Converts this student into a single CSV line for file storage.
     * Commas inside fields are replaced to keep the format simple and safe.
     */
    public String toCsvLine() {
        return escape(id) + "," + escape(name) + "," + escape(course) + "," +
               year + "," + escape(email) + "," + escape(phone);
    }

    private String escape(String value) {
        if (value == null) return "";
        return value.replace(",", ";"); // avoid breaking the CSV format
    }

    /**
     * Builds a Student object back from a stored CSV line.
     */
    public static Student fromCsvLine(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length < 6) return null;
        String id = parts[0];
        String name = parts[1];
        String course = parts[2];
        int year;
        try {
            year = Integer.parseInt(parts[3].trim());
        } catch (NumberFormatException e) {
            year = 0;
        }
        String email = parts[4];
        String phone = parts[5];
        return new Student(id, name, course, year, email, phone);
    }

    @Override
    public String toString() {
        return "Student{" + "id='" + id + "', name='" + name + "'}";
    }
}
