package quizapplication;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Quizzes extends JFrame implements ActionListener {
    JButton submit;
    public  Quizzes(){

        getContentPane().setBackground(Color.gray);
        setLayout(null);

       submit = new JButton("Submit");
       submit.setBounds(600, 520, 120, 30);
       submit.setBackground(Color.blue);
       submit.setForeground(Color.blue);
       submit.addActionListener(this);
       add(submit);


       setTitle("Quizzes");
       setSize(800,600);
       setLocation(350,100);
       setVisible(true);
   }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==submit){
            setVisible(false);
            new Succuss();
        }
    }
}
