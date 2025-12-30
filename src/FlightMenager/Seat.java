package FlightMenager;
import ResarvationAndTicketing.*;

public class Seat  {

    private String seatNum;
    private SeatClass seatClass;
    private double price;
    private boolean reserveStatus;
    private Passanger pass;

    

    public Seat(int row, int col, SeatClass seatClass, double price) {
        this.seatNum = generateID(row, col);
        this.seatClass = seatClass;
        this.price = price;
        this.reserveStatus = false;
        this.pass = null;
    }


    public String generateID(int row, int col) {
        return (row + 1) + String.valueOf((char) ('A' + col));
    }

    public SeatClass getSeatClass() {
		return seatClass;
	}


	public void setSeatClass(SeatClass seatClass) {
		this.seatClass = seatClass;
	}


	public double getPrice() {
		return price;
	}


	public void setPrice(double price) {
		this.price = price;
	}


	public boolean isReserveStatus() {
		return reserveStatus;
	}


	public void setReserveStatus(boolean reserveStatus) {
		this.reserveStatus = reserveStatus;
	}


	public Passanger getPass() {
		return pass;
	}


	public void setPass(Passanger pass) {
		this.pass = pass;
	}


	public void setSeatNum(String seatNum) {
		this.seatNum = seatNum;
	}


	public String getSeatNum() {
        return seatNum;
    }
}
