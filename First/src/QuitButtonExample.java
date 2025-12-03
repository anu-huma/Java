import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;


public class QuitButtonExample extends JFrame {

    public QuitButtonExample() {
        
        initUI();
    }

    private void initUI() {

       JPanel panel = new JPanel();
       getContentPane().add(panel);

       //panel.setLayout(null);

       JLabel quitLabel1 = new JLabel("Click me !!!!!");
       JLabel quitLabel2 = new JLabel("And I will vanish !!!!!");
       quitLabel1.setFont(new Font("Ariel", Font.PLAIN, 62));
       JLabel quitLabel3 = new JLabel();
       quitLabel3.setIcon(new ImageIcon("C:\\Users\\anu.user-PC\\Desktop\\Google.gif"));
       
              
       JButton quitButton = new JButton("Exit");
       //quitButton.setBounds(50, 60, 80, 30);
       quitButton.setFont(new Font("Times New Roman", Font.BOLD, 68));
       
       
       quitButton.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent event) {
               System.out.println("Exiting now ...");
        	   System.exit(0);
          }
       });

       //Added a new button called "Smile !
       JButton smileButton = new JButton("Smile");
       smileButton.setBounds(50, 60, 80, 30);
       smileButton.setFont(new Font("Baltic", Font.PLAIN, 42));
       
       smileButton.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent event) {
        	   System.out.println(":) :) :) :) :) ");
          }
       });

     //Added the google icon
       panel.add(quitLabel3);
       
       panel.add(quitLabel1);
       panel.add(quitButton);
       panel.add(smileButton);
       panel.add(quitLabel2);
              
       setTitle("Quit button");
       setSize(500, 400);
       setLocationRelativeTo(null);
       setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                QuitButtonExample ex = new QuitButtonExample();
                ex.setVisible(true);
            }
        });
    }
}