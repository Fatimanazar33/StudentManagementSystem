package model;

public class Student extends Person {

    private int rollNo;
    private String department;
    private double cgpa;

    public Student(int rollNo, String name, String department, double cgpa) {
        super(name);
        this.rollNo = rollNo;
        this.department = department;
        this.cgpa = cgpa;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    @Override
    public void displayInfo() {
        System.out.println("Student: " + name);
    }
}