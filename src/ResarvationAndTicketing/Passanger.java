package ResarvationAndTicketing;
import FlightMenager.*;
import java.util.LinkedList;
import java.util.List;

public class Passanger implements IDGenerator {
	private  final String passangerID;
	private ContactInfo contactInfo;
	private List<Ticket> tickets;
	private double balance;
	public Passanger( ContactInfo contactInfo, double balance) {
		super();
		this.passangerID = generateID();
		this.contactInfo = contactInfo;
		this.tickets = new LinkedList<>();
		this.balance = balance;
	}
	public String getPassangerID() {
		return passangerID;
	}
	
	public ContactInfo getContactInfo() {
		return contactInfo;
	}
	public void setContactInfo(ContactInfo contactInfo) {
		this.contactInfo = contactInfo;
	}
	public List<Ticket> getTickets() {
		return tickets;
	}
	public void setTickets(List<Ticket> tickets) {
		this.tickets = tickets;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	@Override
	public String generateID() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	
}
