package edu.monmouth.lab2;

public class Student {
	private int age;
	private String name;
	
	public Student(String name, int age) {
		setAge(age);
		setName(name);
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return name + " " +  age;
	}
	

}
