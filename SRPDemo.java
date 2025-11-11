/*
Q3. Refactor a monolithic Student class into:
   - Student (data only)
   - GradeCalculator (calculates average/grade)
   - StudentRepository (simulates saving to local file)

👉 Description:
   Each class now has a single responsibility:
     Student → holds data
     GradeCalculator → computes logic
     StudentRepository → handles persistence
*/

import java.io.*;
import java.util.*;

class Student {
    private final String id;
    private final String name;
    private final List<Double> marks;

    public Student(String id, String name, List<Double> marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public List<Double> getMarks() { return marks; }
}

class GradeCalculator {
    public double average(Student s) {
        return s.getMarks().stream().mapToDouble(Double::doubleValue).average().orElse(0);
    }

    public String grade(Student s) {
        double avg = average(s);
        if (avg >= 90) return "A+";
        if (avg >= 80) return "A";
        if (avg >= 70) return "B";
        if (avg >= 60) return "C";
        return "F";
    }
}

class StudentRepository {
    public void save(Student s) throws IOException {
        FileWriter fw = new FileWriter("students.txt", true);
        fw.write(s.getId() + "," + s.getName() + "," + s.getMarks() + "\n");
        fw.close();
    }
}

public class SRPDemo {
    public static void main(String[] args) throws IOException {
        Student s = new Student("S1", "Deepak", Arrays.asList(88.0, 92.0, 79.0));
        GradeCalculator gc = new GradeCalculator();
        StudentRepository repo = new StudentRepository();

        System.out.println("Average: " + gc.average(s));
        System.out.println("Grade: " + gc.grade(s));
        repo.save(s);
    }
}
