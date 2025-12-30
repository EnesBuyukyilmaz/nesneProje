/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.awt.CardLayout;
import java.awt.HeadlessException;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 *
 * @author enes
 */
public class MainFrame extends JFrame {
    CardLayout cardLayout;
    JPanel container;
    public MainFrame() 
    {
        cardLayout = new CardLayout();
        container = new JPanel(cardLayout);

        JFrame frame = new JFrame();
        
        ChooseFlightOperationPanel choosePanel=new ChooseFlightOperationPanel(container,cardLayout);
        CreateFlight createPanel =
                new CreateFlight(this);
        
        container.add(choosePanel, "choose");
//        container.add(createPanel, "create");

        add(container);

        cardLayout.show(container, "choose");
        setTitle("Flight Management");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void showPanel(String name) {
        cardLayout.show(container, name);
    }
}
