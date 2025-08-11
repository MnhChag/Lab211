//WELCOME TO STUDENT MANAGEMENT
//1. Create
//2. Find and Sort
//3. Update/Delete
//4. Report
//5. Exit
//(Please choose 1 to Create, 2 to Find and Sort, 3 to Update/Delete, 4 to Report and 5 to Exit program).
package Controller;

import Model.Student;
import java.util.*;
import java.lang.*;
import java.io.*;

public class Manager {

    private final static String REGEX_SPACE = "^[A-Za-z0-9\\s]+$";
    private final static String REGEX_NO_SPACE = "^[A-Za-z0-9]+$";

    private Validation validation = new Validation();

    private ArrayList<Student> listStudents = new ArrayList<>();

    public void create() {
        while (true) {
            String id = validation.inputString("Please input your ID student: ", REGEX_NO_SPACE);
            Student findingStudent = checkIDExisted(id);
            if (findingStudent == null) {
                String studentName = validation.inputString("Please input your name student: ", REGEX_SPACE);
                String semester = validation.inputString("Please input your semester student: ", REGEX_NO_SPACE);
                String courseName = validation.inputString("Please input your course name student: ", REGEX_SPACE);
                Student newStudent = new Student(id, studentName, semester, courseName);
                listStudents.add(newStudent);

            } else {
                System.out.println("ID is existed.");
                continue;
            }
            boolean continueOrNo = validation.inputYN("Do you want to continue? (Y or N)");
            if (!continueOrNo) {
                break;
            }
        }

    }

    public Student checkIDExisted(String ID) {
        for (Student student : listStudents) {
            if (student.getID().equals(ID)) { // check bang
                return student;
            }

        }
        return null;
    }

    public void findAndSort() {
        ArrayList<Student> listStudentByName = new ArrayList<>();
        String nameFind = validation.inputString("Type name to find: ", REGEX_SPACE);
        for (Student student : listStudents) {
            if (student.getStudentName().contains(nameFind)) {  //check co name find hay ko
                listStudentByName.add(student);
            }
        }
        Collections.sort(listStudentByName);
        for (Student student : listStudentByName) {
            System.out.println(student.toString());
        }
    }

    public void updateOrDelete() {
        String id = validation.inputString("Enter ID: ", REGEX_NO_SPACE);
        Student findingStudent = checkIDExisted(id);
        if (findingStudent == null) {
            System.out.println("Student is not Existed");

        } else {
            while (true) {
                boolean isUpdate = validation.inputUD("Do you want to continue? (U or D)");
                if (isUpdate == true) {
                    String studentName = validation.inputString("Please input your name student: ", REGEX_SPACE);
                    String semester = validation.inputString("Please input your semester student: ", REGEX_NO_SPACE);
                    String courseName = validation.inputString("Please input your course name student: ", REGEX_SPACE);
                    findingStudent.setStudentName(studentName);
                    findingStudent.setSemester(semester);
                    findingStudent.setCourseName(courseName);

                } else {
                    listStudents.remove(findingStudent);
                }
                boolean continueOrNo = validation.inputYN("Do you want to continue? (Y or N)");
                if (!continueOrNo) {
                    break;
                }
            }
        }

    }

   
    public void displayList() {
        if (listStudents.isEmpty()) {
            System.out.println("No student available.");
            return;
        }

        System.out.printf("%-10s %-20s %-20s %-15s\n", "ID", "Name", "Semester", "Course");
        for (Student student : listStudents) {
            System.out.printf("%-10s %-20s %-20s %-15s\n",
                    student.getID(),
                    student.getStudentName(),
                    student.getSemester(),
                    student.getCourseName()
            );

        }
    }

    public void generage() {
        listStudents.add(new Student("SV001", "A", "Fall", "Java Programming"));
        listStudents.add(new Student("SV002", "A", "Spring", "Web Development"));
        listStudents.add(new Student("SV003", "C", "Summer", "Database Systems"));
        listStudents.add(new Student("SV004", "D", "Fall", "Mobile App Development"));
        listStudents.add(new Student("SV005", "E", "Spring", "Software Engineering"));

    }

}
