package studentmanagementsystem;
import java.util.Scanner;

public class Main {
	public static void main(String args []) {
		Scanner sc= new  Scanner(System.in);
		StudentManager manager = new StudentManager();
		manager.setStudents(FileHandler.loadStudents());
		
		int choice;
		
		do {
			System.out.println("\n ====== STUDENT MANAGEMENT SYSTEM =====");
			
			System.out.println("1. Add Student ");
			System.out.println("2. View Student ");
			System.out.println("3. Search Student");
			System.out.println("4. Delete Student");
			System.out.println("5. Exit");
			System.out.print("Enter your choice");
			
			choice =sc.nextInt();
			
			switch(choice) {
			case 1: 
				System.out.print("Enter ID");
				int id = sc.nextInt();
				sc.nextLine();
				
				System.out.print("Enter NAME");
				String name = sc.nextLine();
				
				
				System.out.print("Enter AGE");
				int age = sc.nextInt();
				sc.nextLine();
				
				System.out.print("Enter COURSE");
				String course = sc.nextLine();
				
				Student student = new Student(name,id,age,course);
				
				manager.addStudents(student);
				
				//saving the student
				FileHandler.saveStudents(manager.getStudents());
				
				break;
				
			case 2:
				manager.viewStudents();
				break;
				
			case 3:
				System.out.print("Enter Studnt ID:");
				int searchId = sc.nextInt();
				Student found = manager.searchStudent(searchId);
				if(found != null) {
					System.out.println(found);
				}else {
					System.out.println("Student not found");
				}
				break;
			
			case 4:
				System.out.print("enter Student Id");
				int deleteId = sc.nextInt();
				boolean deleted = manager.deleteStudent(deleteId);
				if(deleted) {
					FileHandler.saveStudents(manager.getStudents());
					System.out.println("Student deleted");
				
				}else {
					System.out.println("Student not found");
				}
				break;
				
			case 5:
				System.out.println("exiting program...");
				break;
			default:
				System.out.println("Invalid choice. ");
			
			}
			
		}while(choice!=5);
			sc.close();
			
		
		
		
	}
	

}
