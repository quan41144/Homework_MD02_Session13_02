package hwss1302;

import java.util.ArrayList;

public class AttendanceManager implements Manage<Student>{
    ArrayList<Student> studentList = new ArrayList<>();

    @Override
    public void add(Student student) {
        studentList.add(student);
        System.out.println("Added student!");
    }

    @Override
    public void update(int index, Student student) {
        if (index >= 0 && index < studentList.size()) {
            studentList.set(index, student);
            System.out.println("Updated student!");
        }
        else {
            System.out.println("Index out of bounds!");
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < studentList.size()) {
            studentList.remove(index);
            System.out.println("Deleted student!");
        }
        else {
            System.out.println("Index out of bounds!");
        }
    }

    @Override
    public void display() {
        if (studentList.isEmpty()) {
            System.out.println("Nothing to Display!");
        }
        else {
            System.out.println("Student List:");
            for (Student student : studentList) {
                System.out.println("ID: " + student.getId());
                System.out.println("Name: " + student.getName());
                System.out.println("Email: " + student.getEmail());
            }
        }
    }
}
