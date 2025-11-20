package quizapplication;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame implements ActionListener {
       private JButton rules;
       private JButton exit;
       public JLabel name;
       public JTextField nameField;


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==rules){
           String name = ((JTextField)getContentPane().getComponent(3)).getText().toUpperCase();
            setVisible(false);
            new Rules(name);
        }else if(e.getSource()==exit){
            setVisible(false);
    }
}
    public  Login(){
        getContentPane().setBackground(Color.cyan);
        setLayout(null);
        // load and scale the image so its displayed height matches the frame
        ImageIcon rawIcon = new ImageIcon(ClassLoader.getSystemResource("icons/login.jpeg"));
        Image img = rawIcon.getImage().getScaledInstance(600, 500, Image.SCALE_SMOOTH);
        ImageIcon i1 = new ImageIcon(img);
        JLabel image = new JLabel(i1);
        image.setBounds(0,0,600,500);
        add(image);




        JLabel headding = new JLabel("Welcome to QuizPoint");
        // use a shared left X and width so labels align
        int labelX = 700;
        int labelWidth = 400;
        headding.setBounds(labelX, 60, labelWidth, 45);
        headding.setFont(new Font("Viner Hand ITC",Font.ITALIC,30));
        headding.setForeground(Color.black);
        add(headding);

        name = new JLabel("Enter Your Name");
        // place the name label under the heading using the same left X for alignment
        name.setBounds(labelX, 120, labelWidth, 30);
        // slightly smaller font so the text fits and lines look balanced
        name.setFont(new Font("Viner Hand ITC",Font.PLAIN,20));
        name.setForeground(Color.black);
        name.setHorizontalAlignment(SwingConstants.LEFT);
        add(name);

        nameField = new JTextField();
        nameField.setBounds(labelX, 160, 300, 30);
        add(nameField);

        // add a text field for entering the user's name, aligned with the label
        JTextField nameField = new JTextField();
        nameField.setBounds(labelX, 160, 300, 30); // width 300 keeps room for other controls
        nameField.setFont(new Font("SansSerif", Font.PLAIN, 18));
        nameField.setColumns(20);
        nameField.requestFocusInWindow();
        add(nameField);

        rules = new JButton("Rules");
        rules.setBounds(labelX, 220, 120, 30);
        rules.setBackground(Color.blue);
        rules.setForeground(Color.blue);
        rules.addActionListener(this);
        add(rules);

        exit = new JButton("Exit");
        exit.setBounds(labelX + 180, 220, 120, 30);
        exit.setBackground(Color.red);
        exit.setForeground(Color.red);
        exit.addActionListener(this);
        add(exit);




        setSize(1200, 500);
        setLocation(200,150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setVisible(true);

    }

}
