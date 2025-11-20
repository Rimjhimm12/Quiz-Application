package quizapplication;

import javax.swing.*;

public class Succuss extends JFrame{
    public Succuss(){
        JLabel successLabel = new JLabel("Congratulations! You have successfully completed the quiz.");
        successLabel.setBounds(50, 50, 400, 30);
        add(successLabel);

        setTitle("Quiz Completed");
        setSize(500,200);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

}
