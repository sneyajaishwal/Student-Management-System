package studentmanagementsystem;
import java.io.Serializable;

public class Student implements Serializable{
	private String name;
	private int id;
	private int age;
	private String course;
	
	public Student(String name,int id,int age,String course) {
		this.name=name;
		this.id=id;
		this.age=age;
		this.course=course;
	}
	
	public String getName(){
		return name;
	}
	public int getId() {
		return id;
	}
	public int getAge() {
		return age;
		
	}
	public String getCourse() {
		return course;
	}
	
	
	public String toString() {
		return "ID: "+id+
				"NAME: "+name+
				"AGE: "+age+
				"COURSE: "+course;
	}
	
	
	
	
	
	

}
