package FlightMenager;

import java.util.LinkedList;

import ServicesAndManagers.FlightManager;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FlightManager fm = new FlightManager();
		for(Plane each: fm.getPlaneList()) {
			each.setFlights( new LinkedList<Flight>());
		}
		fm.writePlanes();
	}

}
