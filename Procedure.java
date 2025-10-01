/*
 * Class: CMSC203 
 * Instructor: Khandan Vahabzadeh Monshi
 * Description: A medical procedure with basic information
 * Due: 10/02/2025
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Samantha Brodkin
*/

public class Procedure {
	private String name;
	private String date;
	private String practitioner;
	private double cost;
	public Procedure() {
		
	}
	public Procedure (String n, String d) {
		name = n;
		date = d;
	}
	public Procedure (String n, String d, String p, double c) {
		name = n;
		date = d;
		practitioner = p;
		cost = c;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getPractitioner() {
		return practitioner;
	}
	public void setPractitioner(String practitioner) {
		this.practitioner = practitioner;
	}
	public double getCost() {
		return cost;
	}
	public void setCost(double cost) {
		this.cost = cost;
	}
	public String toString() {
		return name +  " " + date + " " + practitioner + " "  + cost;
	}
}
