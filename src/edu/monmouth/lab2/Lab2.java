package edu.monmouth.lab2;

import java.util.ArrayList;
import java.util.Arrays;

public class Lab2 {
	private final static int numOfInts= 10;
	private final static int firstFive=5;
	public static void main(String[] args) {
	
		int[] first= new int[numOfInts];
		Arrays.fill(first, 10);
		
		for (int i=0; i<first.length; i++) {
			first[i]+=i;
		}
		System.out.println("\nEach One Increase by it's index: ");

		System.out.println(Arrays.toString(first));
		
		int[] second;
		second=Arrays.copyOf(first, firstFive);
		System.out.println("\nThe first 5 copied: ");
		System.out.println(Arrays.toString(second));
		
		
		Student student1= new Student("Billy", 10);
		Student student2= new Student("Dave", 9);
		Student student3= new Student("Zac", 8);
		Student student4= new Student("Brian", 7);
		Student student5= new Student("John", 6);
		
		Student[] students= new Student[firstFive];
		students[0]=student1;
		students[1]=student2;
		students[2]=student3;
		students[3]=student4;
		students[4]=student5;
		
		//Printing all elements in the Students Array
		System.out.println("Printing all the elements of ArrayList: ");
		System.out.println(Arrays.toString(students));

		ArrayList<Integer> intList = new ArrayList<Integer>();
		
		for (int i=0; i<first.length; i++) {
			intList.add(first[i]);
		}
		
		System.out.println("\nPrinting the smallest value: ");
		System.out.println(intList.getFirst());
		
		ArrayList<Student> studentList = new ArrayList<>();
		studentList.add(student1);
		studentList.add(student2);
		studentList.add(student3);
		studentList.add(student4);
		studentList.add(student5);
		
		System.out.println("\nSize of StudentList: ");
		System.out.println(studentList.size());
		
		
		int comparedTo=studentList.getFirst().getAge();
		for (int i=0; i<studentList.size(); i++) {
			if (comparedTo < studentList.get(i).getAge()) {
				comparedTo=studentList.get(i).getAge();
			}
		}
		System.out.println("\nOldest Student: ");
		System.out.println(comparedTo);

	}
}

		
	


