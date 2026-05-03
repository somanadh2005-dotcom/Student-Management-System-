package main;

import java.util.List;
import java.util.Scanner;

import dao.StudentDAO;
import model.Student;

import dao.StudentDAO;
import model.Student;

public class App {

	public static void main(String[] args) {

	    Scanner sc = new Scanner(System.in);
	    StudentDAO dao = new StudentDAO();
	    int choice;

	    do {
	        System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
	        System.out.println("1. Add Student");
	        System.out.println("2. View All Students");
	        System.out.println("3. Update Student");
	        System.out.println("4. Delete Student");
	        System.out.println("5. Exit");
	        System.out.print("Enter your choice: ");

	        choice = sc.nextInt();
	        sc.nextLine(); // consume newline

	        switch (choice) {

	            case 1:
	                System.out.print("Enter Name: ");
	                String name = sc.nextLine();

	                System.out.print("Enter Email: ");
	                String email = sc.nextLine();

	                System.out.print("Enter Course: ");
	                String course = sc.nextLine();

	                System.out.print("Enter Age: ");
	                int age = sc.nextInt();

	                Student student = new Student(0, name, email, course, age);
	                if (dao.addStudent(student)) {
	                    System.out.println("Student Added Successfully ✅");
	                } else {
	                    System.out.println("Failed to Add Student ❌");
	                }
	                break;

	            case 2:
	                List<Student> students = dao.getAllStudents();
	                System.out.println("------ Student List ------");
	                for (Student s : students) {
	                    System.out.println(
	                            s.getId() + " | " +
	                            s.getName() + " | " +
	                            s.getEmail() + " | " +
	                            s.getCourse() + " | " +
	                            s.getAge()
	                    );
	                }
	                break;

	            case 3:
	                System.out.print("Enter Student ID to Update: ");
	                int updateId = sc.nextInt();
	                sc.nextLine();

	                System.out.print("Enter New Course: ");
	                String newCourse = sc.nextLine();

	                if (dao.updateStudentCourse(updateId, newCourse)) {
	                    System.out.println("Student Updated Successfully ✅");
	                } else {
	                    System.out.println("Update Failed ❌");
	                }
	                break;

	            case 4:
	                System.out.print("Enter Student ID to Delete: ");
	                int deleteId = sc.nextInt();

	                if (dao.deleteStudent(deleteId)) {
	                    System.out.println("Student Deleted Successfully ✅");
	                } else {
	                    System.out.println("Delete Failed ❌");
	                }
	                break;

	            case 5:
	                System.out.println("Exiting... Thank you!");
	                break;

	            default:
	                System.out.println("Invalid Choice!");
	        }

	    } while (choice != 5);

	    sc.close();
	}
    }

