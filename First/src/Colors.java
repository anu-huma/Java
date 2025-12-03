import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.FlowLayout;
import java.awt.Dimension;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;


public class Colors extends JFrame {

    public Colors() {
        
        initUI();
    }

    private void initUI() {

       JPanel panel = new JPanel();
       getContentPane().add(panel);

       //panel.setLayout(null);
	   panel.setLayout(new FlowLayout(FlowLayout.LEFT));  	
	   
       JButton redButton = new JButton("Color = "+ Color.cyan);
       redButton.setFont(new Font("Ariel", Font.PLAIN, 36));
	   redButton.setContentAreaFilled(false);
       redButton.setOpaque(true);
	   

	   //redButton.setBackground(Color.Red);
/*	
	
       JButton submitButton = new JButton("Submit");
       submitButton.setFont(new Font("Times New Roman", Font.BOLD, 36));
       
	   JTextField dateText = new JTextField("");
	   dateText.setPreferredSize( new Dimension( 200, 40 ) );
       dateText.setFont(new Font("Times New Roman", Font.BOLD, 36));

       JLabel dowLabel = new JLabel("Day Of Week : ");
       dowLabel.setFont(new Font("Ariel", Font.PLAIN, 36));

 	   JTextField dowText = new JTextField("");
	   dowText.setPreferredSize( new Dimension( 250, 40 ) );
	   dowText.setFont(new Font("Times New Roman", Font.BOLD, 36));

       JPanel dummyPanel = new JPanel();
	   dummyPanel.setPreferredSize(new Dimension(490,40));
   
       submitButton.addActionListener(new ActionListener() {

           @Override
           public void actionPerformed(ActionEvent event) {
               System.out.println("You entered : " + dateText.getText());
			   LocalDate birthDate = LocalDate.parse(dateText.getText(),DateTimeFormatter.BASIC_ISO_DATE);
		       java.time.DayOfWeek dayOfWeek = birthDate.getDayOfWeek();
			   dowText.setText(dayOfWeek.toString());
           }
       });

       
       //Add components to the UI panel
       panel.add(dateLabel);
       panel.add(dateText);
       panel.add(submitButton);
	   panel.add(dummyPanel);
	   panel.add(dowLabel);
       panel.add(dowText);
	   
              
  */
	   panel.add(redButton);
	   
	   setTitle("Colors");
       setSize(900, 400);
       setLocationRelativeTo(null);
       setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Colors ex = new Colors();
                ex.setVisible(true);
            }
        });
    }
}