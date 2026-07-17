package com.college.sms;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles all persistence for Student records.
 * Data is stored in a simple CSV text file so the project needs
 * no external database or JDBC driver — everything works out of the box.
 */
public class StudentDAO {

    private static final String DATA_DIR = "data";
    private static final String FILE_NAME = DATA_DIR + File.separator + "students.csv";

    public StudentDAO() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /** Loads every student currently saved in the file. */
    public List<Student> loadAll() {
        List<Student> students = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return students;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Student s = Student.fromCsvLine(line);
                if (s != null) students.add(s);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return students;
    }

    /** Overwrites the file with the given list (used after add/update/delete). */
    public void saveAll(List<Student> students) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                writer.write(s.toCsvLine());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean idExists(String id) {
        for (Student s : loadAll()) {
            if (s.getId().equalsIgnoreCase(id)) return true;
        }
        return false;
    }

    public void addStudent(Student student) {
        List<Student> students = loadAll();
        students.add(student);
        saveAll(students);
    }

    public boolean updateStudent(Student updated) {
        List<Student> students = loadAll();
        boolean found = false;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equalsIgnoreCase(updated.getId())) {
                students.set(i, updated);
                found = true;
                break;
            }
        }
        if (found) saveAll(students);
        return found;
    }

    public boolean deleteStudent(String id) {
        List<Student> students = loadAll();
        boolean removed = students.removeIf(s -> s.getId().equalsIgnoreCase(id));
        if (removed) saveAll(students);
        return removed;
    }

    public List<Student> search(String keyword) {
        List<Student> result = new ArrayList<>();
        String lower = keyword.toLowerCase().trim();
        for (Student s : loadAll()) {
            if (s.getId().toLowerCase().contains(lower) ||
                s.getName().toLowerCase().contains(lower) ||
                s.getCourse().toLowerCase().contains(lower)) {
                result.add(s);
            }
        }
        return result;
    }
}
