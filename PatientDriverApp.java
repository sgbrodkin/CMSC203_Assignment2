/*
 * Class: CMSC203 
 * Instructor: Khandan Vahabzadeh Monshi
 * Description: Requests and displays information on a patient and procedures
 * Due: 10/02/2025
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Samantha Brodkin
*/

import java.util.Scanner;
public class PatientDriverApp {
	static Scanner kb = new Scanner(System.in);
	static String first;
	static String middle;
	static String last;
	static String streetAddress;
	static String city;
	static String state;
	static int ZIP;
	static String phoneNum;
	static String emergencyName;
	static String emergencyPhone;
	static String name;
	static String date;
	static String practitioner;
	static double cost;
	
	public static void main(String[] args) {
		System.out.print("Please enter the patient's first name: ");
		first = kb.nextLine();
		System.out.print("Please enter the patient's middle name: ");
		middle = kb.nextLine();
		System.out.print("Please enter the patient's last name: ");
		last = kb.nextLine();
		System.out.print("Please enter the patient's street address: ");
		streetAddress = kb.nextLine();
		System.out.print("Please enter the patient's city of residence: ");
		city = kb.nextLine();
		System.out.print("Please enter the patient's state of residence: ");
		state = kb.nextLine();
		System.out.print("Please enter the patient's ZIP code: ");
		ZIP = kb.nextInt();
		kb.nextLine();
		System.out.print("Please enter the patient's phone number: ");
		phoneNum = kb.nextLine();
		System.out.print("Please enter the emergency contact's name: ");
		emergencyName = kb.nextLine();
		System.out.print("Please enter the emergency contact's phone number: ");
		emergencyPhone = kb.nextLine();
		Patient me = new Patient(first, middle, last, streetAddress, city, state, ZIP, phoneNum, emergencyName, emergencyPhone);
		System.out.print("Enter the name of a procedure: ");
		name = kb.nextLine();
		System.out.print("Enter the date of the procedure: ");
		date = kb.nextLine();
		System.out.print("Enter the name of the practitioner: ");
		practitioner = kb.nextLine();
		System.out.print("Enter the cost of the procedure: ");
		cost = kb.nextDouble();
		kb.nextLine();
		Procedure p1 = new Procedure(name, date, practitioner, cost);
		System.out.print("Enter the name of a procedure: ");
		name = kb.nextLine();
		System.out.print("Enter the date of the procedure: ");
		date = kb.nextLine();
		Procedure p2 = new Procedure(name, date);
		System.out.print("Enter the name of the practitioner: ");
		p2.setPractitioner(kb.nextLine());
		System.out.print("Enter the cost of the procedure: ");
		p2.setCost(kb.nextDouble());
		kb.nextLine();
		Procedure p3 = new Procedure();
		System.out.print("Enter the name of a procedure: ");
		p3.setName(kb.nextLine());
		System.out.print("Enter the date of the procedure: ");
		p3.setDate(kb.nextLine());
		System.out.print("Enter the name of the practitioner: ");
		p3.setPractitioner(kb.nextLine());
		System.out.print("Enter the cost of the procedure: ");
		p3.setCost(kb.nextDouble());
		kb.nextLine();
		displayPatient(me);
		displayProcedure(p1);
		displayProcedure(p2);
		displayProcedure(p3);
		System.out.printf("Total Charges: $%,.2f",calculateTotalCharges(p1,p2,p3));
		System.out.println("\n");
		System.out.println("Student Name: Samantha Brodkin");
		System.out.println("M#: M21125173");
		System.out.println("Due Date: 2/10/25");
	}
	public static void displayPatient(Patient patient) {
		System.out.println(patient.toString());
	}
	public static void displayProcedure(Procedure procedure) {
		System.out.println("\t" + procedure.toString());
	}
	public static double calculateTotalCharges(Procedure p1, Procedure p2, Procedure p3) {
		return p1.getCost()+p2.getCost()+p3.getCost();
	}
}
