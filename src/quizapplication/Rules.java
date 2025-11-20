package quizapplication;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Rules extends JFrame implements ActionListener {
    JButton start;
    JButton exit;

    public Rules(String username) {
    getContentPane().setBackground(Color.cyan);
   // String userName = loginPage.nameField.getText().toUpperCase();
    JLabel header = new JLabel("Welcome "+username+" to QuizPoint");
    // use a shared left X and width so labels align
    int labelX = 200;
    int labelWidth = 600;
    header.setBounds(labelX, 20, labelWidth, 25);
    header.setFont(new Font("Viner Hand ITC",Font.ITALIC,30));
    header.setForeground(Color.black);
    add(header);

    JLabel headding = new JLabel("Rules of Quiz");
    // use a shared left X and width so labels align
    int x = 50;
    int y = 100;
    headding.setBounds(x, 40, y, 50);
    headding.setFont(new Font("Viner Hand ITC",Font.ITALIC,15));
    headding.setForeground(Color.black);
    add(headding);


    JLabel quizRules = new JLabel();
    // use a shared left X and width so labels align
    quizRules.setBounds(35, 50, 700, 300);
    quizRules.setFont(new Font("Viner Hand ITC",Font.ITALIC,10));
    quizRules.setForeground(Color.black);
    quizRules.setText(

            "<html>"+
                    "1. Keep your answers short and to the point." + "<br><br>" +
                    "2. No smiling at your neighbor—they’re nervous too." + "<br><br>" +
                    "3. All questions are compulsory. No exceptions." + "<br><br>" +
                    "4. Cry softly if needed. We understand." + "<br><br>" +
                    "5. Wise students answer; fools ask unnecessarily." + "<br><br>" +
                    "6. Don’t panic if others finish early—focus on yourself." + "<br><br>" +
                    "7. Stay calm. This quiz isn’t for the faint-hearted." + "<br><br>" +
                    "8. Good Luck, "+username+"!"+"<br><br>" +
                    "<html>"
    );
    add(quizRules);


    start = new JButton("Start");
    start.setBounds(x, 420, 120, 30);
    start.setBackground(Color.blue);
    start.setForeground(Color.blue);
    start.addActionListener(this);
    add(start);

    exit = new JButton("Exit");
    exit.setBounds(x + 180, 420, 120, 30);
    exit.setBackground(Color.red);
    exit.setForeground(Color.red);
    exit.addActionListener(this);
    add(exit);


    setLayout(null);
    setSize(1000,500);
    setLocation(200,150);
    setVisible(true);
}

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==start){
            setVisible(false);
            new Quizzes();
        } else if (e.getSource()==exit) {
            setVisible(false);
        }

    }
}

