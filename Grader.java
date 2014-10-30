package edu.sbcc.hw6.grade;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import edu.sbcc.hw6.one.Instructor;
import edu.sbcc.hw6.one.Person;
import edu.sbcc.hw6.one.Student;
import edu.sbcc.hw6.two.Employee;
import edu.sbcc.hw6.two.Executive;
import edu.sbcc.hw6.two.Manager;

public class Grader {

	public static int score;
	public static ArrayList<String> names;
	public static ArrayList<String> majors;
	public static ArrayList<String> salaries;
	public static ArrayList<String> departments;

	@Test
	public void testPerson() {
		setRandomName();
		setRandomBirthYear();
		Person person = new Person(name, birthYear);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Person class",
				"Name: " + name + "\nBirth Year: " + birthYear + "\n",
				person.toString());
		setRandomName();
		setRandomBirthYear();
		person = new Person(name, birthYear);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Person class",
				"Name: " + name + "\nBirth Year: " + birthYear + "\n",
				person.toString());
		setRandomName();
		setRandomBirthYear();
		person = new Person(name, birthYear);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Person class",
				"Name: " + name + "\nBirth Year: " + birthYear + "\n",
				person.toString());
		score += 5;
	}

	@Test
	public void testStudent() {
		setRandomName();
		setRandomBirthYear();
		setRandomMajor();
		Student student = new Student(name, birthYear, major);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Student class",
				"Name: " + name + "\nBirth Year: " + birthYear + "\n"
						+ "Major: " + major + "\n", student.toString());
		setRandomName();
		setRandomBirthYear();
		setRandomMajor();
		student = new Student(name, birthYear, major);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Student class",
				"Name: " + name + "\nBirth Year: " + birthYear + "\n"
						+ "Major: " + major + "\n", student.toString());
		setRandomName();
		setRandomBirthYear();
		setRandomMajor();
		student = new Student(name, birthYear, major);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Student class",
				"Name: " + name + "\nBirth Year: " + birthYear + "\n"
						+ "Major: " + major + "\n", student.toString());
		score += 5;
	}

	@Test
	public void testInstructor() {
		setRandomName();
		setRandomBirthYear();
		setRandomSalary();
		Instructor instructor = new Instructor(name, birthYear, salary);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Instructor class",
				"Name: " + name + "\nBirth Year: " + birthYear + "\n"
						+ "Salary: " + salary + "\n", instructor.toString());
		setRandomName();
		setRandomBirthYear();
		setRandomSalary();
		instructor = new Instructor(name, birthYear, salary);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Instructor class",
				"Name: " + name + "\nBirth Year: " + birthYear + "\n"
						+ "Salary: " + salary + "\n", instructor.toString());
		setRandomName();
		setRandomBirthYear();
		setRandomSalary();
		instructor = new Instructor(name, birthYear, salary);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Instructor class",
				"Name: " + name + "\nBirth Year: " + birthYear + "\n"
						+ "Salary: " + salary + "\n", instructor.toString());

		score += 5;
	}

	@Test
	public void testEmployee() {
		setRandomName();
		setRandomSalary();
		Employee employee = new Employee(name, salary);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Employee class",
				"Name: " + name + "\nSalary: " + salary + "\n",
				employee.toString());
		setRandomName();
		setRandomSalary();
		employee = new Employee(name, salary);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Employee class",
				"Name: " + name + "\nSalary: " + salary + "\n",
				employee.toString());
		setRandomName();
		setRandomSalary();
		employee = new Employee(name, salary);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Employee class",
				"Name: " + name + "\nSalary: " + salary + "\n",
				employee.toString());
		score += 5;
	}

	@Test
	public void testManager() {
		setRandomName();
		setRandomSalary();
		setRandomDepartment();
		Manager manager = new Manager(name, salary, department);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Manager class",
				"Name: " + name + "\nSalary: " + salary + "\nDepartment: "
						+ department + "\n", manager.toString());
		setRandomName();
		setRandomSalary();
		setRandomDepartment();
		manager = new Manager(name, salary, department);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Manager class",
				"Name: " + name + "\nSalary: " + salary + "\nDepartment: "
						+ department + "\n", manager.toString());
		setRandomName();
		setRandomSalary();
		setRandomDepartment();
		manager = new Manager(name, salary, department);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Manager class",
				"Name: " + name + "\nSalary: " + salary + "\nDepartment: "
						+ department + "\n", manager.toString());
		score += 5;
	}

	@Test
	public void testExecutive() {
		setRandomName();
		setRandomSalary();
		setRandomDepartment();
		Executive executive = new Executive(name, salary, department);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Executive class",
				"Name: " + name + "\nSalary: " + salary + "\nDepartment: "
						+ department + "\n" + "I am overpayed for no reason!\n",
				executive.toString());
		setRandomName();
		setRandomSalary();
		setRandomDepartment();
		executive = new Executive(name, salary, department);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Executive class",
				"Name: " + name + "\nSalary: " + salary + "\nDepartment: "
						+ department + "\n" + "I am overpayed for no reason!\n",
				executive.toString());
		setRandomName();
		setRandomSalary();
		setRandomDepartment();
		executive = new Executive(name, salary, department);
		assertEquals(
				"Check the format of the string returned from your toString() method in your Executive class",
				"Name: " + name + "\nSalary: " + salary + "\nDepartment: "
						+ department + "\n" + "I am overpayed for no reason!\n",
				executive.toString());
		score += 5;
	}

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		names = new ArrayList<String>();
		names.add("David Gowans");
		names.add("Tyler Durden");
		names.add("Darth Vader");
		names.add("The Joker");
		names.add("Han Solo");
		names.add("Dr. Hannibal Lecter");
		names.add("Indiana Jones");
		names.add("The Dude");

		majors = new ArrayList<String>();
		majors.add("Computer Science");
		majors.add("English");
		majors.add("Math");
		majors.add("Engineering");
		majors.add("Biology");
		majors.add("Physics");

		salaries = new ArrayList<String>();
		salaries.add("$40,000");
		salaries.add("$60,000");
		salaries.add("$70,000");
		salaries.add("$75,000");
		salaries.add("$85,000");
		salaries.add("$10,000");
		salaries.add("$100,000,000");

		departments = majors;

		score = 0;
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
		System.out.println("Your total score = " + score + "/30");
	}

	private void setRandomName() {
		name = names.get((int) Math.random() * names.size());
	}

	private void setRandomMajor() {
		major = majors.get((int) Math.random() * majors.size());
	}

	private void setRandomSalary() {
		salary = salaries.get((int) Math.random() * salaries.size());
	}

	private void setRandomBirthYear() {
		birthYear = Integer.toString(((int) Math.random() * 100) + 1915);
	}

	private void setRandomDepartment() {
		department = departments.get((int) Math.random() * departments.size());
	}

	private String major;
	private String name;
	private String birthYear;
	private String salary;
	private String department;
}
