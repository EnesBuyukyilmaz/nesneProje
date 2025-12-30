package ResarvationAndTicketing;
import FlightMenager.*;
import java.time.LocalDate;

public class Resarvation {
	private static int resarvationCounter =0;//keep track of resarvation number to generate resarvation id
	private final String resarvationCode;
	private Flight flight;
	private Passanger passanger;
	private Seat seat;
	private LocalDate dateOfResarvation;
	
	
	
	public LocalDate getDateOfResarvation() {
		return dateOfResarvation;
	}




	public void setDateOfResarvation(LocalDate dateOfResarvation) {
		this.dateOfResarvation = dateOfResarvation;
	}




	public String getResarvationCode() {
		return resarvationCode;
	}




	public Flight getFlight() {
		return flight;
	}




	public Passanger getPassanger() {
		return passanger;
	}




	public Seat getSeat() {
		return seat;
	}




	public Resarvation( Flight flight, Passanger passanger, Seat seat) {
		this.resarvationCode = generateResarvationID();
		this.flight = flight;
		this.passanger = passanger;
		this.seat = seat;
		dateOfResarvation = LocalDate.now();
	}




	String generateResarvationID() {
		String resarvationId = "R";
		if (resarvationCounter<10) {
			resarvationId += "00";
			resarvationId += new String(Integer.toString(resarvationCounter));
		}else if (resarvationCounter<100) {
			resarvationId += "0";
			resarvationId += new String(Integer.toString(resarvationCounter));

		}else {
			resarvationId += new String(Integer.toString(resarvationCounter));

		}
		
		
		
		return resarvationId;
		
	}
}
