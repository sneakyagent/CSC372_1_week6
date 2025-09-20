package a1;

import java.util.ArrayList;
import java.util.List;

public class main {
	public static void main(String[] args) {
		List<Student> students = new ArrayList<>();
		students.add(new Student(104, "Hannah", "Denver, CO"));
		students.add(new Student(101, "Savi", "Milwaukee, WI"));
		students.add(new Student(110, "Eddie", "Cleveland, OH"));
		students.add(new Student(102, "Andrew", "Chicago, IL"));
		students.add(new Student(106, "Kelly", "Toronto, ON"));
		students.add(new Student(103, "Luke", "Madison, WI"));
		students.add(new Student(109, "Christina", "Phoenix, AZ"));
		students.add(new Student(105, "Fran", "Tampa, FL"));
		students.add(new Student(107, "Jay", "Miami, FL"));
		students.add(new Student(108, "Erin", "Vancouver, BC"));

		System.out.println("Original:");
		print(students);

		BubbleSort.bubbleSort(students, new StudentComparators.ByRollno());
		System.out.println("\nSorted by rollno:");
		print(students);

		BubbleSort.bubbleSort(students, new StudentComparators.ByName());
		System.out.println("\nSorted by name:");
		print(students);
	}

	private static void print(List<Student> list) {
		for (Student s : list) {
			System.out.println(s);
		}
	}
}