import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class TemperatureConverterFrame extends JFrame implements ActionListener {
   private JLabel farLabel;     // Label for hourly salary
   private JLabel celLabel;      // Label for yearly salary
   private JLabel farUnitLabel;
   private JLabel celUnitLabel;
   private JTextField farField;  // Displays hourly salary 
   private JTextField celField; // Displays yearly salary
   private JButton farButton;   // Triggers salary calculation
   private JButton celButton;
   /* Constructor creates GUI components and adds GUI components
      using a GridBagLayout. */
      TemperatureConverterFrame() {
      // Used to specify GUI component layout
      GridBagConstraints positionConst = null;

      // Set frame's title
      setTitle("Temperature Converter");

      // Set hourly and yearly salary labels
      farLabel = new JLabel("Temperature in Fahrenheit:");
      celLabel = new JLabel("Temperatrue in Celcius:");
      farUnitLabel = new JLabel("°F");
      celUnitLabel = new JLabel("°C");
      celField = new JTextField(15);
      celField.setEditable(true);
      celField.setText("0");


      farField = new JTextField(15);
      farField.setText("32");
      farField.setEditable(true);

      // Create a "Calculate" button
      farButton = new JButton("Convert Fahrenheit to Celcius");
      celButton = new JButton("Convert Celcius to Fahrenheit");
      
      // Use "this" class to handle button presses
      farButton.addActionListener(this);
      celButton.addActionListener(this);

      // Use a GridBagLayout
      setLayout(new GridBagLayout());
      positionConst = new GridBagConstraints();

      // Specify component's grid location
      positionConst.gridx = 0;
      positionConst.gridy = 0;
      
      // 10 pixels of padding around component
      positionConst.insets = new Insets(10, 10, 10, 10);
      
      // Add component using the specified constraints
      add(farLabel, positionConst);

      positionConst.gridx = 1;
      positionConst.gridy = 0;
      positionConst.insets = new Insets(10, 10, 10, 10);
      add(farField, positionConst);

      positionConst.gridx = 2;
      positionConst.gridy = 0;
      positionConst.insets = new Insets(10, 10, 10, 10);
      add(farUnitLabel, positionConst);

      positionConst.gridx = 2;
      positionConst.gridy = 1;
      positionConst.insets = new Insets(10, 10, 10, 10);
      add(celUnitLabel, positionConst);

      positionConst.gridx = 0;
      positionConst.gridy = 1;
      positionConst.insets = new Insets(10, 10, 10, 10);
      add(celLabel, positionConst);

      positionConst.gridx = 1;
      positionConst.gridy = 1;
      positionConst.insets = new Insets(10, 10, 10, 10);
      add(celField, positionConst);

      positionConst.gridx = 0;
      positionConst.gridy = 2;
      positionConst.insets = new Insets(10, 10, 10, 10);
      add(farButton, positionConst);

      positionConst.gridx = 1;
      positionConst.gridy = 2;
      positionConst.insets = new Insets(10, 10, 10, 10);
      add(celButton, positionConst);
   }

   /* Method is automatically called when an event 
      occurs (e.g, button is pressed) */
   @Override
   public void actionPerformed(ActionEvent event) {
      String userInput;      // User specified hourly wage
      double temperature;        // Hourly wage

      JButton sourceEvent = (JButton) event.getSource();

      // Get user's wage input
      if (sourceEvent == farButton){
      userInput = farField.getText();
      temperature = Double.parseDouble(userInput);
      celField.setText(Double.toString((temperature - 32) * (5.0/9.0)));
      }
      else if (sourceEvent == celButton){
        userInput = celField.getText();
        temperature = Double.parseDouble(userInput);
        farField.setText(Double.toString((temperature * (9.0/5.0)) + 32));

      }
   }

   /* Creates a SalaryCalculatorFrame and makes it visible */
   public static void main(String[] args) {
      // Creates SalaryLabelFrame and its components
      TemperatureConverterFrame myFrame = new TemperatureConverterFrame();

      myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      myFrame.pack();
      myFrame.setVisible(true);
   }
}