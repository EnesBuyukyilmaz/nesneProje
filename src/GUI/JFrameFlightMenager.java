package GUI;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.nio.charset.MalformedInputException;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.LinkedList;
import java.util.Vector;

import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import javax.swing.SpinnerNumberModel;

import FlightMenager.*;
import ServicesAndManagers.FlightManager;
public class JFrameFlightMenager implements ActionListener{
	LocalTime localTime;
	JButton buttonAddNewFlight ;
	String departurePlace;
	String arrivalPlace;
	JComboBox<String> comboBox;
	JComboBox<String> comboBox2;
	JButton pick;
	LocalDate localDate;
	JSpinner spinner ;
	FlightManager flightManager  = new FlightManager();
	JSpinner hour ;
	JSpinner timeSpinner;
	JButton timeButton;
	JButton submitButton;
	JLabel plane;
	JPanel choosePlanePanel;
	JComboBox<Plane> planeComboBox = new JComboBox<Plane>();
	Plane selectedPlane =null ;
	int convenientPlaneLenght;
	JSpinner duration;
	JPanel durationPanel;
	JSpinner minutes ;
	public JFrameFlightMenager() {
		JFrame frame = new JFrame();
		JPanel destinationpanel = new JPanel();
		Route[] routes = Route.genarateRoutes();
		JPanel mainPanel= new JPanel();
		JPanel dateTimePanel = new JPanel();
		JPanel panelComboBoxDeparture = new JPanel();
		JPanel panelComboBoxArrival= new JPanel();
		JLabel departureLabel = new JLabel("From :");
		JLabel arrivalLabel = new JLabel("To :");
		JLabel pickaDate = new JLabel("Pick a Date");
		JLabel pickHour= new JLabel("Pick Hour");
		JPanel submitPanel= new JPanel(); 
		submitButton = new JButton("Submit and Show Available Planes");
		submitButton.setFocusable(false);
		submitButton.addActionListener(this);
		submitPanel.add(submitButton);
		timeButton = new JButton("Pick Time");
		timeButton.addActionListener(this);
		pick = new JButton("Submit ");
		pick.setFocusable(false);
		pick.addActionListener(this);
		comboBox = new JComboBox<String>(Route.destinations);
		comboBox2 = new JComboBox<String>(Route.destinations);
		comboBox.insertItemAt("Plase Select a destination", 0);comboBox2.insertItemAt("Plase Select a destiantion", 0);
		comboBox.setSelectedIndex(0);comboBox2.setSelectedIndex(0);
		panelComboBoxDeparture.add(departureLabel);panelComboBoxArrival.add(comboBox);
		choosePlanePanel= new JPanel();
		plane = new JLabel("Choose a Available Plane:");

		choosePlanePanel.add(plane);
		choosePlanePanel.setVisible(false);
		planeComboBox.addActionListener(this);
		panelComboBoxArrival.add(arrivalLabel);panelComboBoxArrival.add(comboBox2);
		comboBox.addActionListener(this);
		comboBox2.addActionListener(this);
		durationPanel = new JPanel();
		buttonAddNewFlight = new JButton();
		buttonAddNewFlight.addActionListener(this);
		buttonAddNewFlight.setText("Add New Flights");
		buttonAddNewFlight.setFocusable(false);
//		buttonAddNewFlight.setPreferredSize( new Dimension(200,200));
		buttonAddNewFlight.setFont(new Font( "Italic" , Font.BOLD,12));
		int height = 680;
		int width = 1200;
		frame.setSize(width,height);
//		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//		JLabel label = new JLabel();
//		label.setBounds(0,0,100,100);
//		label.setText("ENES");
//		frame.setLayout(null);
//		frame.add(label);
//		frame.add(buttonAddNewFlight);
		JLabel durationLabel = new JLabel("Select the duration of the flight Hour :");
		JLabel durationLabelMin = new JLabel("Minute :");
		choosePlanePanel.add(durationLabel);
		durationPanel.add(durationLabel);
		
		SpinnerDateModel model = new SpinnerDateModel();
        spinner = new JSpinner(model);
        SpinnerDateModel timeModel = new SpinnerDateModel();
        timeSpinner = new JSpinner(timeModel);

        duration = new JSpinner(timeModel); 
        minutes = new JSpinner(  new SpinnerNumberModel(0, 0, 60 , 1));
        JSpinner.NumberEditor minuteEditor =
                new JSpinner.NumberEditor(minutes, "00");
        // Sadece saat:dakika göster
        JSpinner.DateEditor timeEditor =
                new JSpinner.DateEditor(timeSpinner, "HH:mm");
        timeSpinner.setEditor(timeEditor);
        // Tarih formatı
        JSpinner.DateEditor editor =
                new JSpinner.DateEditor(spinner, "dd/MM/yyyy");
        spinner.setEditor(editor);
        duration = new JSpinner(
                new SpinnerNumberModel(1, 0, 24 , 1) // dakika
        );
        JSpinner.NumberEditor durationEditor =
                new JSpinner.NumberEditor(duration, "00");
        minutes.setEditor(minuteEditor);
        duration.setEditor(durationEditor);
        durationPanel.add(duration);
//        durationPanel.setVisible(false);
        destinationpanel.add(panelComboBoxDeparture);
        destinationpanel.add(panelComboBoxArrival);
        durationPanel.add(durationLabelMin);
        durationPanel.add(minutes);
        choosePlanePanel.add(planeComboBox);
        choosePlanePanel.add(buttonAddNewFlight);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.	Y_AXIS));
        mainPanel.setBounds(0,200,width,height/3);
		mainPanel.add(destinationpanel);
		//dateTimePanel.add(pick);
		dateTimePanel.add(pickaDate);

		dateTimePanel.add(spinner);
		dateTimePanel.add(pickHour);
		dateTimePanel.add(timeSpinner);
		
		mainPanel.add(dateTimePanel);
		mainPanel.add(durationPanel);
		mainPanel.add(submitPanel);
		mainPanel.add(choosePlanePanel);
		frame.setLayout(null);
		frame.add(mainPanel);
		
		frame.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e){
		if(e.getSource()==comboBox) {
			
		}else if (e.getSource() == comboBox2) {
					}else if(e.getSource() == pick) {
			//			flightManager.convenientPlanes(localTime, localDate);
			
			
		}else if (e.getSource()==submitButton) {
			int hours = (int) duration.getValue();
			int mins  = (int) minutes.getValue();

			LocalTime flightDuration = LocalTime.of(hours, mins);

			Date date = (Date) spinner.getValue();
			localDate = date.toInstant()
			        .atZone(ZoneId.systemDefault())
			        .toLocalDate();
			Date time  = (Date) timeSpinner.getValue();
			localTime = time.toInstant()
			        .atZone(ZoneId.systemDefault())
			        .toLocalTime();

			System.out.println(localTime);
			System.out.println(localDate);
			if(comboBox2.getSelectedIndex()==0) {
				arrivalPlace = null;
//				JOptionPane.showMessageDialog(null, "Please pick a valid destination", "", JOptionPane.ERROR_MESSAGE);;;
				
				
			}else {
				
				arrivalPlace = (String)comboBox2.getSelectedItem();
				System.err.println(arrivalPlace);

			}

			if(comboBox.getSelectedIndex()==0) {
				departurePlace = null;
//				JOptionPane.showMessageDialog(null, "Please pick a valid destination", "", JOptionPane.ERROR_MESSAGE);;;
				
			}else {//0dan baska indexler
				
				departurePlace = (String)comboBox.getSelectedItem();
				System.err.println(departurePlace);
			}	
			if(departurePlace==null||arrivalPlace==null ||(departurePlace==arrivalPlace) ) {
				JOptionPane.showMessageDialog(null, "Please pick a valid route", "", JOptionPane.ERROR_MESSAGE);
			}else {
				
				
				Vector<Plane> planes = flightManager.convenientPlanes(localTime, localDate,flightDuration);

				if (planes.size() > 0) {

				    planeComboBox.setModel(new DefaultComboBoxModel<>(planes));

				    choosePlanePanel.setVisible(true);
//				    durationPanel.setVisible(true);

//				    choosePlanePanel.revalidate();
				    choosePlanePanel.repaint();

				} else {
				    JOptionPane.showMessageDialog(
				        null,
				        "There is no any available plane at the specified date!",
				        "",
				        JOptionPane.ERROR_MESSAGE
				    );

				    choosePlanePanel.setVisible(false);
				    durationPanel.setVisible(false);
				}
			}
		}else if (e.getSource() == planeComboBox) {
			selectedPlane = (Plane) planeComboBox.getSelectedItem();
			
		}else if (e.getSource()==buttonAddNewFlight) {
			int hours = (int) duration.getValue();
			int mins  = (int) minutes.getValue();

			LocalTime flightDuration = LocalTime.of(hours, mins);
			Plane selectedPlane = (Plane)planeComboBox.getSelectedItem() ;
			if(flightDuration.getHour()!=0 || flightDuration.getMinute()>20) {
				String flightID=flightManager.createFlights(new Route(arrivalPlace,departurePlace), localDate, localTime, selectedPlane, flightDuration);
				
				Vector<Plane> planes = flightManager.convenientPlanes(localTime, localDate,flightDuration);
				System.err.println("addNewFlght");
				for(Plane  each: planes) {
					System.out.println(each);
				}
				planeComboBox.setModel(new DefaultComboBoxModel<>(planes));
				choosePlanePanel.repaint();
				JOptionPane.showMessageDialog(
				        null,
				        "Flight with the ID of " +flightID+"is added!" ,
				        "",
				        JOptionPane.INFORMATION_MESSAGE
				    );

			}else {
				JOptionPane.showMessageDialog(
				        null,
				        "Adding Operations is unsuccesful .Because you selected not a valid duration" ,
				        "",
				        JOptionPane.INFORMATION_MESSAGE
				    );
			}
		
		}

	}
}
