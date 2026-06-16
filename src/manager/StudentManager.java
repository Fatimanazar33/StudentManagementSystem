package manager;

import java.util.ArrayList;
import model.Student;

public class StudentManager {
	public static StudentManager instance = new StudentManager();

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public Student searchStudent(int rollNo) {

        for (Student s : students) {
            if (s.getRollNo() == rollNo) {
                return s;
            }
        }
        return null;
    }

    public boolean deleteStudent(int rollNo) {

        Student s = searchStudent(rollNo);

        if (s != null) {
            students.remove(s);
        }
		return false;
    }

	public boolean updateStudent(int roll, String name, String dept, double cgpa) {
		// TODO Auto-generated method stub
		return false;
	}
}