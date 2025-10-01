/*
 * Class: CMSC203 
 * Instructor: Khandan Vahabzadeh Monshi
 * Description: A patient with basic information
 * Due: 10/02/2025
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Samantha Brodkin
*/

public class Patient {
	private String first;
	private String middle;
	private String last;
	private String streetAddress;
	private String city;
	private String state;
	private int ZIP;
	private String phoneNum;
	private String emergencyName;
	private String emergencyPhone;
	public Patient() {
		
	}
	public Patient(String f, String m, String l) {
		first = f;
		middle = m;
		last = l;
	}
	public Patient(String f, String m, String l, String stAddress, String city, String state, int z, String p, String eN, String eP) {
		first = f;
		middle = m;
		last = l;
		streetAddress = stAddress;
		this.city = city;
		this.state = state;
		ZIP = z;
		phoneNum = p;
		emergencyName = eN;
		emergencyPhone = eP;
	}
	public String getFirst() {
		return first;
	}
	public void setFirst(String first) {
		this.first = first;
	}
	public String getMiddle() {
		return middle;
	}
	public void setMiddle(String middle) {
		this.middle = middle;
	}
	public String getLast() {
		return last;
	}
	public void setLast(String last) {
		this.last = last;
	}
	public String getStreetAddress() {
		return streetAddress;
	}
	public void setStreetAddress(String streetAddress) {
		this.streetAddress = streetAddress;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public int getZIP() {
		return ZIP;
	}
	public void setZIP(int zIP) {
		ZIP = zIP;
	}
	public String getPhoneNum() {
		return phoneNum;
	}
	public void setPhoneNum(String phoneNum) {
		this.phoneNum = phoneNum;
	}
	public String getEmergencyName() {
		return emergencyName;
	}
	public void setEmergencyName(String emergencyName) {
		this.emergencyName = emergencyName;
	}
	public String getEmergencyPhone() {
		return emergencyPhone;
	}
	public void setEmergencyPhone(String emergencyPhone) {
		this.emergencyPhone = emergencyPhone;
	}
	public String buildFullName() {
		return first + " " + middle + " " + last;
	}
	public String buildAddress() {
		return streetAddress + " " + city + " " + state + " " + ZIP;
	}
	public String buildEmergencyContact() {
		return emergencyName + " " + emergencyPhone;
	}
	public String toString() {
		return "Name: " + buildFullName()+ "\nAddress: " + buildAddress() + "\nEmergency Contact: " + buildEmergencyContact();
	}
}
