package FlightMenager;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;



public class Plane implements IDGenerator,java.io.Serializable{
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static int idNumber;
	private String planeID;
    private String planeModel;
    private int capacity;
    private Map<Flight, Seat[][]> seatMatrix;   
    private LinkedList<Flight> flights;

    public void setFlights(LinkedList<Flight> flights) {
		this.flights = flights;
	}
	public Plane( String planeModel, int capacity){
        this.planeID = generateID();
        this.planeModel = planeModel;
        this.capacity = capacity;
        this.flights = new LinkedList<Flight>();
        this.seatMatrix = new ConcurrentHashMap<>();;
    }
    public static void setIdNumber(int idNo) {
    	idNumber = idNo;
    }
    public boolean addFlight(Flight newFlight) {
    	boolean add =true;
    	for(Flight each: this.flights) {
    		if(each==newFlight) {
    			add = false;
    		}
    	}
    	if(add) {
    		flights.add(newFlight);
    		Seat[][] seatsArrangementsOfthatFLight = new Seat[6][capacity/6];
    		int indexRow =0;
    		int indexColumn=0;
    		for(Seat[] each:seatsArrangementsOfthatFLight) {
    			indexRow++;
    			
    			for(Seat each2:each) {
    				indexColumn++;
    				SeatClass seatType ;
    				if(indexRow<5 &&indexColumn<5) {
    					 seatType = SeatClass.ECONOMY;
    				}else {
    					seatType = SeatClass.BUSINESS;
    				}
    				each2  = new Seat(indexRow, indexColumn, seatType, indexColumn);
    			}
    		}
    		seatMatrix.put(newFlight, seatsArrangementsOfthatFLight);
    	}else {
    		System.err.println("cannot add flight into list");
    		return false;
    	}
    	
    	return true;
    }
    public void findAndRemoveFlight(Flight flight) {
    	boolean control = true;
    	for(int i =0;i<flights.size()&&control;i++) {
    		if(flights.get(i).getFlightNum().equals(flight.getFlightNum())){
    			control = false;
    			//mapten silinecek
    			//her bir passangerdan ucusu silip bakiyelerine geri yukleme yapilacak
    			System.err.println("flights to remove"  + flights.get(i));
    			flights.remove(i);
    		}
    	}
    }
    public  void updateFlight(Flight flight) {
    	for(int i =0;i<flights.size();i++) {
    		if(flights.get(i).getFlightNum().equals(flight.getFlightNum())){
    			//mapten silinecek
    			//her bir passangerdan ucusu silip bakiyelerine geri yukleme yapilacak
    			flights.set(i, flight);
    		}
    	}
	}
    @Override
    public String generateID() {
    	idNumber++;
    	Integer a = idNumber;
        return "P-" + a.toString();
    }

    public String getPlaneID() {
        return planeID;
    }

    public String getPlaneModel() {
        return planeModel;
    }

    public int getCapacity() {
        return capacity;
    }

    public Seat[][]getSeatMatrix(Flight flight) {
        return this.seatMatrix.get(flight);
    }

    public LinkedList<Flight> getFlights() {
        return flights;
    }
	
    public String toString() {
		
    	
    	return "PlaneId : "  + planeID +"       Model : " +planeModel+ "           Capacity : " + capacity;
    	
    }
}
