package FlightMenager;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.Map;

public class Route implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public static String[] destinations = {"Istanbul","Ankara","Izmir","Bursa","Adana"};
	public static Route[] genarateRoutes() {
		String[] destinations = {"Istanbul","Bursa","Izmir","Ankara","Adana"};
		LinkedList<Route> routes = new LinkedList<Route>();
		Route []  routesArray = new Route[5*5];
		int index=0;
		for(int i =0; i<5;i++) {
			for(int j =i+1; j<5;j++) {
				routesArray[index] = new Route(destinations[j],destinations[i]);
				index++;
				routes.add(new Route(destinations[j],destinations[i]));
			}
		}
		return routesArray;
	}
	public static LinkedList<Map<String,String>>routes;
    public String arrival;
    public String departure;
    public String getArrival() {
        return arrival;
    }

    public String getDeparture() {
        return departure;
    }
    public boolean sameRoute(Route route) {
		
    	if(route.getDeparture().equals(departure) &&route.getArrival().equals(this.arrival))  {
    		
    		return true;
    	}
    	return false;
    	
    }
    public Route(String arrival, String departure) {
        this.arrival = arrival;
        this.departure = departure;
    }
    
    public String toString() {
    	return "Departure : " + this.departure +" Arrival :" + this.arrival;
    }
}
