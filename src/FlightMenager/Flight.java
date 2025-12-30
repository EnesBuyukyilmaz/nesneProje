package FlightMenager;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;


 public class Flight implements IDGenerator,java.io.Serializable{
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String flightNum;
    private Route route;
    private LocalDate date;
    private LocalTime departureHour;
    private LocalTime duration; 
    private Plane plane;
    public static int idNumber=0;
    private LocalTime arrivalTime;
    private LocalDate arrivalDate;
    private LocalDateTime dateTime;
    public LocalDateTime getDateTime() {
		return dateTime;
	}

	public LocalTime getArrivalTime() {
		return arrivalTime;
	}

	public LocalDate getArrivalDate() {
		return arrivalDate;
	}

	public Flight(Route route, LocalDate date, LocalTime hour, Plane plane,LocalTime duration) {
        this.dateTime = LocalDateTime.of(date,hour); 
		this.flightNum = generateID();
        this.route = route;
        this.date = date;
        this.departureHour = hour;
        this.duration = duration;
        this.plane = plane;
        this.plane.getFlights().add(this);
        arrivalDate = LocalDate.of(date.getYear(),date.getMonthValue(),date.getDayOfMonth());
        if(hour.toSecondOfDay() + duration.toSecondOfDay()>24*60*60) {
        	arrivalDate.plusDays(1);
        }
        arrivalTime = LocalTime.of(hour.getHour(), hour.getMinute());
        arrivalTime.plusSeconds(duration.toSecondOfDay() + hour.toSecondOfDay());
       
    }
	public String toString() {
		return "Flight Number : "+flightNum  + " Route : " +route + " Date: " +date + " " +departureHour + "Plane " + getPlane().getPlaneID()+"Duration " +duration ;
	}	
    public static void setIdNumber(int idNo) {
    	idNumber = idNo;
    }
    @Override
    public String generateID() {
    	idNumber++;

        return "F-" + Integer.toString(idNumber);
    }

    public String getFlightNum() {
        return flightNum;
    }

    public Route getRoute() {
        return route;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getDepartureHour() {
        return departureHour;
    }

    public LocalTime getDuration() {
        return duration;
    }

    public Plane getPlane() {
        return plane;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setHour(LocalTime hour) {
        this.departureHour = hour;
    }

    public void setDuration(LocalTime duration) {
        this.duration = duration;
    }

    public void setPlane(Plane plane) {
        this.plane = plane;
    }

	public void updateDate(LocalDateTime localDateTime) {
		// TODO Auto-generated method stub
		this.date = localDateTime.toLocalDate();
		this.departureHour = localDateTime.toLocalTime();
		arrivalTime = LocalTime.of(departureHour.getHour(), departureHour.getMinute());
        arrivalTime.plusSeconds(duration.toSecondOfDay() + departureHour.toSecondOfDay());
        arrivalDate = LocalDate.of(date.getYear(),date.getMonthValue(),date.getDayOfMonth());
        if(departureHour.toSecondOfDay() + duration.toSecondOfDay()>24*60*60) {
        	arrivalDate.plusDays(1);
        }
        dateTime  = LocalDateTime.of(date, departureHour);
        
	}
	public void updatePlane(Plane plane) {
		this.plane = plane;
	}
    
    
}
