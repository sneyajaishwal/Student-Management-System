package studentmanagementsystem;

import java.io.*;
import java.util.ArrayList;

public class FileHandler {
	private static final String FILE_NAME = "students.dat";
	
//save students to file
	public static void saveStudents(ArrayList<Student> students) {
		try {
			FileOutputStream fout = new FileOutputStream(FILE_NAME);
			ObjectOutputStream oos = new ObjectOutputStream(fout);
			oos.writeObject(students);
			fout.close();
			oos.close();
			System.out.println("data saved successfully");
		}catch(IOException e) {
			System.out.println("Error saving the data");
	    }
		
	}
	
	public static  ArrayList<Student> loadStudents() {
		try{
			
			FileInputStream fin= new FileInputStream(FILE_NAME);
			ObjectInputStream ois = new ObjectInputStream(fin);
			ArrayList<Student> students = (ArrayList<Student> ) ois.readObject();
			fin.close();
			ois.close();
			return students;
			}catch(Exception e) {
				return new ArrayList<>();
				
			}
	}

}
