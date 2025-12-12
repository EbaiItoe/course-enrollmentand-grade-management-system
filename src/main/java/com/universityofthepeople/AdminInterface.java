package com.universityofthepeople;

import java.util.*;

class Student {
    // Private instance variables
    private String name;
    private final String id;
    private final Map<Course, Double> enrolledCourses = new HashMap<>();

    // Constructor
    public Student(String name, String id) {
        this.name = name;
        this.id = id;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getId() { return id; }

    // Enroll student in a course
    public void enrollInCourse(Course course) {
        if (course.getCurrentEnrollment() >= course.getMaxCapacity()) {
            System.out.println("Course " + course.getCourseCode() + " is full.");
            return;
        }
        enrolledCourses.put(course, null);
        course.incrementEnrollment();
        System.out.println(name + " enrolled in " + course.getCourseCode());
    }

    // Assign grade to student for a course
    public void assignGrade(Course course, double grade) {
        if (!enrolledCourses.containsKey(course)) {
            System.out.println("Student not enrolled in this course.");
            return;
        }
        enrolledCourses.put(course, grade);
        System.out.println("Grade " + grade + " assigned to " + name + " for " + course.getCourseCode());
    }

    // Calculate overall grade
    public double calculateOverallGrade() {
        double sum = 0;
        int count = 0;
        for (Double grade : enrolledCourses.values()) {
            if (grade != null) {
                sum += grade;
                count++;
            }
        }
        return count == 0 ? 0 : sum / count;
    }
}

class Course {
    // Private instance variables
    private String courseCode;
    private String name;
    private int maxCapacity;
    private int currentEnrollment = 0;

    // Static variable to track total enrollment across all courses
    private static int totalEnrolledStudents = 0;

    // Constructor
    public Course(String courseCode, String name, int maxCapacity) {
        this.courseCode = courseCode;
        this.name = name;
        this.maxCapacity = maxCapacity;
    }

    // Getters
    public String getCourseCode() { return courseCode; }
    public String getName() { return name; }
    public int getMaxCapacity() { return maxCapacity; }
    public int getCurrentEnrollment() { return currentEnrollment; }

    // Increment enrollment
    public void incrementEnrollment() {
        if (currentEnrollment < maxCapacity) {
            currentEnrollment++;
            totalEnrolledStudents++;
        }
    }

    // Static method to get total enrolled students
    public static int getTotalEnrolledStudents() {
        return totalEnrolledStudents;
    }
}

class CourseManagement {
    // Static variables
    private static List<Course> courses = new ArrayList<>();
    private static Map<Student, Double> overallGrades = new HashMap<>();

    // Add new course
    public static void addCourse(String code, String name, int capacity) {
        Course course = new Course(code, name, capacity);
        courses.add(course);
        System.out.println("Course " + code + " added.");
    }

    // Enroll student
    public static void enrollStudent(Student student, Course course) {
        student.enrollInCourse(course);
    }

    // Assign grade
    public static void assignGrade(Student student, Course course, double grade) {
        student.assignGrade(course, grade);
    }

    // Calculate overall grade
    public static void calculateOverallGrade(Student student) {
        double grade = student.calculateOverallGrade();
        overallGrades.put(student, grade);
        System.out.println("Overall grade for " + student.getName() + ": " + grade);
    }

    // Get course by code
    public static Course getCourse(String code) {
        for (Course c : courses) {
            if (c.getCourseCode().equals(code)) return c;
        }
        return null;
    }
}

public class AdminInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Student> students = new HashMap<>();

        while (true) {
            System.out.println("\n--- Administrative Menu ---");
            System.out.println("1. Add Course");
            System.out.println("2. Add Student");
            System.out.println("3. Enroll Student");
            System.out.println("4. Assign Grade");
            System.out.println("5. Calculate Overall Grade");
            System.out.println("6. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Course Code: ");
                    String code = sc.nextLine();
                    System.out.print("Course Name: ");
                    String name = sc.nextLine();
                    System.out.print("Max Capacity: ");
                    int cap = sc.nextInt();
                    CourseManagement.addCourse(code, name, cap);
                    break;
                case 2:
                    System.out.print("Student Name: ");
                    String sName = sc.nextLine();
                    System.out.print("Student ID: ");
                    String sId = sc.nextLine();
                    students.put(sId, new Student(sName, sId));
                    System.out.println("Student added.");
                    break;
                case 3:
                    System.out.print("Student ID: ");
                    String eId = sc.nextLine();
                    System.out.print("Course Code: ");
                    String eCode = sc.nextLine();
                    Student eStudent = students.get(eId);
                    Course eCourse = CourseManagement.getCourse(eCode);
                    if (eStudent != null && eCourse != null) {
                        CourseManagement.enrollStudent(eStudent, eCourse);
                    } else {
                        System.out.println("Invalid student or course.");
                    }
                    break;
                case 4:
                    System.out.print("Student ID: ");
                    String gId = sc.nextLine();
                    System.out.print("Course Code: ");
                    String gCode = sc.nextLine();
                    System.out.print("Grade: ");
                    double grade = sc.nextDouble();
                    Student gStudent = students.get(gId);
                    Course gCourse = CourseManagement.getCourse(gCode);
                    if (gStudent != null && gCourse != null) {
                        CourseManagement.assignGrade(gStudent, gCourse, grade);
                    } else {
                        System.out.println("Invalid student or course.");
                    }
                    break;
                case 5:
                    System.out.print("Student ID: ");
                    String cId = sc.nextLine();
                    Student cStudent = students.get(cId);
                    if (cStudent != null) {
                        CourseManagement.calculateOverallGrade(cStudent);
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

