import java.util.ArrayList;
import java.io.*;
import java.util.*;
class Student{
	String name;
	int rollno;
	char grade;
	Student(String name,int rollno, char grade){
		this.name=name;
		this.rollno=rollno;
		this.grade=grade;
	}
	void display(){
		System.out.println("Name: "+name);
		System.out.println("Rollno: "+ rollno);
		System.out.println("Grade: "+grade);
	}
}
class StudentMS{
	ArrayList<Student> student=new ArrayList<>();
	void addstudent(Student s){
		student.add(s);
		try{
			FileWriter fw=new FileWriter("SMS.txt",true);
			fw.append(s.name + ", " + s.rollno + ", " + s.grade + "\n");
			fw.close();
		}
		catch(Exception e){
			System.out.println(e);
		}
		System.out.println("Student added");
	}
	void readfile(){
		try{
			FileReader fr=new FileReader("SMS.txt");
			BufferedReader br=new BufferedReader(fr);
			String data;
			while((data=br.readLine()) !=null){
				System.out.println(data);
			}
			br.close();
		}
		catch(Exception e){
			System.out.print(e);
		}
	}
	void loadfile(){
		try{
			FileReader fr=new FileReader("SMS.txt");
			BufferedReader br=new BufferedReader(fr);
			String data;
			while((data=br.readLine())!=null){
				String parts[] = data.split(",");
				String name = parts[0];
				int rollno = Integer.parseInt(parts[1].trim());
				char grade = parts[2].trim().charAt(0);
				Student s = new Student(name, rollno, grade);
				student.add(s);
			}
			br.close();
		}
		catch(Exception e){
			System.out.print(e);
		}
	}
	void displaystudent(){
		if(student.isEmpty()){
			System.out.print("No student");
		}
		else{
			for(int i=0;i<student.size();i++){
				student.get(i).display();
				System.out.println();
			}
		}
	}
	void search(int rollno){
		for(int i=0;i<student.size();i++){
			if(student.get(i).rollno==rollno){
				student.get(i).display();
				System.out.println();
				return;
			}
		}
		System.out.print("not found");
	}
	void removeStudent(int rollno){
		for(int i=0;i<student.size();i++){
			if(student.get(i).rollno==rollno){
				student.remove(i);
				System.out.println("removed");
				return;
			}
		}
		System.out.print("Not found");
	}
	void menu(){
		Scanner sc=new Scanner(System.in);
		while(true){
			System.out.println();
			System.out.println("====Student Management System====");
			System.out.println("1. displaystudent");
			System.out.println("2. search");
			System.out.println("3. addstudent");
			System.out.println("4. removeStudent");
			System.out.println("5. Exit");
			System.out.println();
			System.out.println("Enter option: ");
			int option=sc.nextInt();
			if(option==1){
				displaystudent();
			}
			else if(option==2){
				System.out.println("Enter rollno: ");
				int rolno=sc.nextInt();
				search(rolno);
			}
			else if(option==3){
				System.out.println("Enter name: ");
				sc.nextLine();
				String name=sc.nextLine();
				if(name.trim().isEmpty()){
					System.out.println("Invalide name");
					continue;
				}
				System.out.println("Enter rollno: ");
				int rolno=sc.nextInt();
				if(rolno<=0){
					System.out.println("Invalide roll no");
					continue;
				}
				System.out.println("Enter grade: ");
				char grade=sc.next().charAt(0);
				if(grade!='A' && grade!='B' && grade!='C' && grade!='D' && grade!='F') {
                    System.out.println("Invalid grade");
                    continue;
                }
				Student s = new Student(name, rolno, grade);
				addstudent(s);
			}
			else if(option==4){
				System.out.println("Enter rollno: ");
				int rolno=sc.nextInt();
				removeStudent(rolno);
			}
			else if(option==5){
				break;
			}
			else{
				System.out.println("Enter valid option");
			}
		}
	}
}
class SMS{
	public static void main(String[] args){
		StudentMS obj=new StudentMS();
		obj.loadfile();
		obj.menu();
	}
}