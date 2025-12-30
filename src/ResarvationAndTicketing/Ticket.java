package ResarvationAndTicketing;

import FlightMenager.IDGenerator;

public class Ticket implements IDGenerator{
	private  final String ticketID;
	private Resarvation resarvation;
	private double price;
	private boolean BaggaceAllowance;

	public Ticket(Resarvation resarvation) {
		this.ticketID = generateID();
		this.resarvation = resarvation;
		
		
	}
	//add reservation
	//generate price based on duration and seat type
	public Resarvation getResarvation() {
		return resarvation;
	}
	public void setResarvation(Resarvation resarvation) {
		this.resarvation = resarvation;
	}
	public boolean isBaggaceAllowance() {
		return BaggaceAllowance;
	}
	public void setBaggaceAllowance(boolean baggaceAllowance) {
		BaggaceAllowance = baggaceAllowance;
	}
	public String getTicketID() {
		return ticketID;
	}
	
	
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	@Override
	public String generateID() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	
	
	
	
}
