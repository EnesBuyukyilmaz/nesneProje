package ResarvationAndTicketing;

public class ContactInfo {
	private String name;
	private String surname;
	private boolean gender ; //true for male
	private String mail;
	public ContactInfo(String name, String surname, boolean gender, String mail) {
		super();
		this.name = name;
		this.surname = surname;
		this.gender = gender;
		this.mail = mail;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSurname() {
		return surname;
	}
	public void setSurname(String surname) {
		this.surname = surname;
	}
	public boolean isGender() {
		return gender;
	}
	public void setGender(boolean gender) {
		this.gender = gender;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	
}
