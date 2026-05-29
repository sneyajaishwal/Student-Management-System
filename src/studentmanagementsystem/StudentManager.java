package studentmanagementsystem;
import java.util.ArrayList;


public class StudentManager {
	private ArrayList<Student> students = new ArrayList<>();
	
	//add students
	public void addStudents(Student student) {
		students.add(student);
		System.out.println("student added successfully.");
	
	}
	//view students
	public void viewStudents() {
		if(students.isEmpty()) {
			System.out.println("student not found.");
			return;
		}
		
		for(Student s : students) {
			System.out.println(s);
		}
	}
	//search student by id
	public Student searchStudent(int id) {
		for(Student s : students) {
			if(s.getId()==id) {
				return s;
			}
		}
		return null;
		
	}
	//Delete student
	public boolean deleteStudent(int id) {
		Student student =searchStudent(id);
		
		if(student != null) {
			students.remove(student);
			return true;
			
		}
		return false;
	}
	
	//getter for     serialization
	public ArrayList<Student> getStudents() {
		return students;
	}
	
	//Setter for lading data
	public void setStudents(ArrayList<Student> students) {
		this.students=students;
	}
	
	

}
