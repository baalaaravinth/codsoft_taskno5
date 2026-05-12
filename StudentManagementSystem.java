// StudentManagementSystem.java

import java.io.*;
import java.util.ArrayList;

public class StudentManagementSystem {

    private ArrayList<Student> students;

    public StudentManagementSystem() {

        students = new ArrayList<>();
    }

    public void addStudent(Student student) {

        students.add(student);

        System.out.println("Student Added Successfully!");
    }

    public void displayStudents() {

        if (students.isEmpty()) {

            System.out.println("No Students Found.");
            return;
        }

        for (Student s : students) {

            System.out.println(s);
        }
    }

    public Student searchStudent(int rollNumber) {

        for (Student s : students) {

            if (s.getRollNumber() == rollNumber) {

                return s;
            }
        }

        return null;
    }

    public void removeStudent(int rollNumber) {

        Student s = searchStudent(rollNumber);

        if (s != null) {

            students.remove(s);

            System.out.println("Student Removed Successfully!");

        } else {

            System.out.println("Student Not Found.");
        }
    }

    public void editStudent(int rollNumber, String newName,
                            String newGrade, String newDepartment) {

        Student s = searchStudent(rollNumber);

        if (s != null) {

            s.setName(newName);
            s.setGrade(newGrade);
            s.setDepartment(newDepartment);

            System.out.println("Student Updated Successfully!");

        } else {

            System.out.println("Student Not Found.");
        }
    }

    public void saveToFile() {

        try {

            ObjectOutputStream oos =
                    new ObjectOutputStream(
                            new FileOutputStream("students.txt"));

            oos.writeObject(students);

            oos.close();

        } catch (Exception e) {

            System.out.println("Error Saving File.");
        }
    }

    public void loadFromFile() {

        try {

            ObjectInputStream ois =
                    new ObjectInputStream(
                            new FileInputStream("students.txt"));

            students = (ArrayList<Student>) ois.readObject();

            ois.close();

        } catch (Exception e) {

            System.out.println("No Previous Data Found.");
        }
    }
}