package ServicesAndManagers;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

import FlightMenager.*;
public class FlightManager {
	private ArrayList<Plane> planeList;
	private ArrayList<Flight> flightList;
	private Plane[] planeListArray;
	public ArrayList<Plane> getPlaneList() {
		return planeList;
	}
	public ArrayList<Flight> getFlightList() {
		return flightList;
	}
	public FlightManager() {
//		planeList = new ArrayList<Plane>();
		flightList = new ArrayList<Flight>();
		planeList = readPlanes();
		flightList = readFlights();
	}
	public Plane[] getPlaneListArray() {
		return planeListArray;
	}
	private ArrayList<Flight> readFlights() {
		// TODO Auto-generated method stub
		ArrayList<Flight> flights = new ArrayList<Flight>();
		try {
			ObjectInputStream reader  = new ObjectInputStream(new FileInputStream(new File("Files","Flights")));
			Integer  a = (Integer) reader.readObject();
			
			for(int i = 0;i<a;i++) {
				flights.add((Flight) reader.readObject()) ;
				System.out.println(flights.get(i));
			}
			Flight.setIdNumber(a);
			System.err.println(a+"idnumber values");
			reader.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		return flights;
	}
	public void writeFlights() {//save flights
		// TODO Auto-generated method stub
//		ArrayList<Flight> flights = new ArrayList<Flight>();
		
		try {
			ObjectOutputStream writer  = new ObjectOutputStream(new FileOutputStream(new File("Files","Flights")));
			writer.writeObject(flightList.size());
			
			for(int i = 0;i<flightList.size();i++) {
				writer.writeObject(flightList.get(i)) ;
				System.out.println(flightList.get(i));
				
			}
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	private ArrayList<Plane> readPlanes() {
		ArrayList<Plane> planes = new ArrayList<Plane>();
		try {
			ObjectInputStream reader  = new ObjectInputStream(new FileInputStream(new File("Files","Planes")));
			Integer  a = (Integer) reader.readObject();
			planeListArray = new Plane[a];
			for(int i = 0;i<a;i++) {
				planes.add((Plane) reader.readObject()) ;
				planeListArray[i] =planes.getLast();
				System.out.println(planes.get(i).getPlaneID());
			}
			Plane.setIdNumber(a);
			System.err.println(a+"idnumber values");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		return planes;
	}
	public void writePlanes(){//save planes
		try {
			ObjectOutputStream writer  = new ObjectOutputStream(new FileOutputStream(new File("Files","Planes")));
			writer.writeObject(planeList.size());
			
			for(int i = 0;i<planeList.size();i++) {
				writer.writeObject(planeList.get(i)) ;
				System.out.println(planeList.get(i));
				
			}
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public Vector<Plane> convenientPlanes(LocalTime departureHour, LocalDate departureDate,LocalTime duration){//call after picking the hour and date
		Vector<Plane> availablePlanes = new Vector<Plane>();
		for(Plane eachPlane: this.planeList) {
			boolean isAvailable = true;
			for(Flight eachFlight : eachPlane.getFlights()) {
//				System.err.println(eachFlight.getFlightNum()+"dongu icinde");
//				int startingHour = eachFlight.getDepartureHour().getHour();
//				int startingMinute = eachFlight.getDepartureHour().getMinute();
//				int arrivalHour = startingHour + eachFlight.getDuration().getHour();
//				int arrivalMinute = startingMinute + eachFlight.getDuration().getMinute();
//				int newArrival = hour.getHour()+duration.getHour();
//				int newDeparature = hour.getHour();
				LocalDateTime flightDepartureDateTime =
				        LocalDateTime.of(eachFlight.getDate(), eachFlight.getDepartureHour());

				LocalDateTime flightArrivalDateTime =
				        flightDepartureDateTime.plusSeconds(eachFlight.getDuration().toSecondOfDay());

				LocalDateTime newDepartureDateTime =
				        LocalDateTime.of(departureDate, departureHour);

				LocalDateTime newArrivalDateTime =
				        newDepartureDateTime.plusSeconds(duration.toSecondOfDay());

				if (!(newArrivalDateTime.isBefore(flightDepartureDateTime)
				   || newDepartureDateTime.isAfter(flightArrivalDateTime))) {

				    System.out.println("false");
				    isAvailable = false;
				}

				
				
			}
			if(isAvailable) {
				availablePlanes.add(eachPlane);
//				System.err.println(eachPlane);
				
			}
		}
		return availablePlanes;
		
	}
	public String createFlights(Route route, LocalDate date, LocalTime hour, Plane plane,LocalTime duration) {
		Flight newFlight= new Flight(route,date,  hour,  plane, duration);
		
		flightList.add(newFlight);
		
		return newFlight.getFlightNum();
	}
	
	public ArrayList<Flight> listAvailableFlights(Route route) {//rotaya bagli olarak ucuslari bulmak
		// TODO Auto-generated method stub
		//for a flight to be available it needs to be on the same route specified by the user and date should be after now
		ArrayList<Flight> availableFlightList = new ArrayList<Flight>();
		System.err.println(route + "route");
		for(Flight eachFlight: this.flightList) {
			if(eachFlight.getRoute().sameRoute(route)
					&&eachFlight.getDateTime().isAfter(LocalDateTime.now())) {
				System.err.println("available flight"  + eachFlight);
				availableFlightList.add(eachFlight);
			}
			
		}
		
		return availableFlightList;
	}
	public ArrayList<Flight> listAvailableFlights(String destination, boolean isDeparture) {//departure ise true girilip destination degeri departure place olacak
																							// false ise destination ==arrival
		
		ArrayList<Flight> availableFlightList = new ArrayList<Flight>();
		System.err.println(destination + "route");
		for(Flight eachFlight: this.flightList) {
			if(isDeparture) {
				
				if(eachFlight.getRoute().getDeparture().equals(destination)
						&&eachFlight.getDateTime().isAfter(LocalDateTime.now())) {
					System.err.println("available flight"  + eachFlight);
					availableFlightList.add(eachFlight);
				}
			}else {
				if(eachFlight.getRoute().getArrival().equals(destination)
						&&eachFlight.getDateTime().isAfter(LocalDateTime.now())) {
					System.err.println("available flight"  + eachFlight);
					availableFlightList.add(eachFlight);
				}
			}
			
		}
		return availableFlightList;
	}
	public ArrayList<Flight> getAvailableFlightList() {//tek kosul zaman
		ArrayList<Flight> availableFlightList = new ArrayList<Flight>();
	
		for(Flight eachFlight: this.flightList) {
			
				
				if(eachFlight.getDateTime().isAfter(LocalDateTime.now())) {
					System.err.println("available flight"  + eachFlight);
					availableFlightList.add(eachFlight);
				}
			
				
			
		
		}
		return availableFlightList;
	}
	public void cancelFlight(String valueAt) {//if 
		// TODO Auto-generated method stub
		boolean control = true;
		System.err.println("value " + valueAt);
		for(int i = 0;i<flightList.size()&&control;i++) {
			if(flightList.get(i).getFlightNum().equals(valueAt)) {
				control =false;
				findAndRemoveFlightFromPlaneList(flightList.get(i));
				flightList.remove(i);
				
			}
		}
	}
	public void findAndRemoveFlightFromPlaneList(Flight flight) {
		boolean control = true;
		for(int i = 0;i<planeList.size()&&control;i++) {
			int index =0;
			for(Flight eachFlight : planeList.get(i).getFlights()) {
				if(eachFlight.getFlightNum().equals(flight.getFlightNum())) {
					control =false;
					
					planeList.get(i).getFlights().remove(index);
				}
				index++;
			}
			
		}
		
	}
	public Plane findPlane(Flight flight) {
		boolean control = true;
		for(int i = 0;i<planeList.size()&&control;i++) {
			int index =0;
			for(Flight eachFlight : planeList.get(i).getFlights()) {
				if(eachFlight.getFlightNum().equals(flight.getFlightNum())) {
					return planeList.get(i);
					
//					planeList.get(i).getFlights().remove(index);
				}
				
				index++;
			}
			
		}
		return null;
		
	}
	public Plane findPlane(String toString) {
		
		
		for(Plane eachPlane : planeList) {
			if(eachPlane.toString().equals(toString)) {
				return eachPlane;
			}
		}
		return null;
		
		
	}
	public Flight findFlight(String string) {
		for(Flight each : flightList) {
			if(each.getFlightNum().equals(string)) {
				return each;
				
			}
		}
		return null;
	}
	public void updatePlane(Plane PlaneToUpdate, Flight flight) {
		// TODO Auto-generated method stub
		Plane planeToRemoveFlight = findPlane(flight);
		
		planeToRemoveFlight.findAndRemoveFlight(flight);
		flight.setPlane(PlaneToUpdate);
		PlaneToUpdate.addFlight(flight);
		
		
	}
	
}
