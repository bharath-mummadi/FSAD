package task1;
import java.util.*;
class student{
	String name;
	int rollno;
	int[] marks;
	
		void setter(String name , int rollno,int[] marks)
	{
			this.name=name;
			this.rollno=rollno;
			this.marks=marks;
			
	}
		
		void getter()
		{
			System.out.println("Name of the student: " + name);
			System.out.println("Rollno of the student: " + rollno);
			System.out.println("Marks of the student: ");
				for(int marks:marks)
				{
					System.out.println(marks + " ");
				}
		}
}

public class task {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter name of student: ");
		String name = sc.next();
		
		System.out.println("Enter the rollno of student: ");
		int rollno = sc.nextInt();
		
		System.out.println("Enter number of subject: ");
		int n =sc.nextInt();
		int[] marks = new int[n];
		
		for(int i=0;i<n;i++)
		{
			System.out.println("Enter marks of subject " + (i+1) + " :");
			marks[i]=sc.nextInt();
			
		}
		
		student st= new student();
		st.setter(name,rollno,marks);
		st.getter();
		sc.close();
		
		
		
	}

}
