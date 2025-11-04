package com.example;

import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();

        // CREATE
        Student s1 = new Student("Alice", "alice@gmail.com", "Computer Science");
        dao.saveStudent(s1);

        // READ
        List<Student> students = dao.getAllStudents();
        students.forEach(System.out::println);

        // UPDATE
        Student s2 = dao.getStudent(1);
        if (s2 != null) {
            s2.setCourse("Data Science");
            dao.updateStudent(s2);
        }

        // DELETE
        dao.deleteStudent(1);

        HibernateUtil.shutdown();
    }
}
