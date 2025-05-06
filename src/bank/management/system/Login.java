package bank.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login extends JFrame implements ActionListener {
	
	JTextField textField;
	JPasswordField passwordField;
	JButton clear, signUp,signIn;
	JLabel label1,label2,label3;
	
	
	public Login() {
		
		super(" Bank Management System");
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
		Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(350,20,100,100);
		add(image);
		
		ImageIcon ii1 = new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
		Image ii2 = ii1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
		ImageIcon ii3 = new ImageIcon(ii2);
		JLabel iimage = new JLabel(ii3);
		iimage.setBounds(660,315,100,100);
		add(iimage);
		
		label1 = new JLabel("Welcome to ATM !");
		label1.setBounds(235,125,450,40);
		label1.setForeground(Color.WHITE);
		label1.setFont(new Font("AvantGarde",Font.BOLD,38));
		add(label1);
		
		label2 = new JLabel("Card No. ");
		label2.setBounds(140,190,375,30);
		label2.setForeground(Color.WHITE);
		label2.setFont(new Font("Ralway",Font.BOLD,25));
		add(label2);
		
		label3 = new JLabel("PIN No. ");
		label3.setBounds(140,250,450,40);
		label3.setForeground(Color.WHITE);
		label3.setFont(new Font("Ralway",Font.BOLD,25));
		add(label3);
		
		textField = new JTextField();
		textField.setBounds(300,190,275,30);
		textField.setFont(new Font("Arial",Font.BOLD,14));
		add(textField);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(300,250,275,30);
		passwordField.setFont(new Font("Arial",Font.BOLD,14));
		add(passwordField);
		
		
		signIn = new JButton("SIGN IN");
		signIn.setBackground(Color.BLACK);
		signIn.setForeground(Color.WHITE);
		signIn.setBounds(300,300,120,35);
		signIn.addActionListener(this);
		add(signIn);
		
		clear = new JButton("CLEAR");
		clear.setBackground(Color.BLACK);
		clear.setForeground(Color.WHITE);
		clear.setBounds(455,300,120,35);
		clear.addActionListener(this);
		add(clear);
		
		signUp = new JButton("SIGN UP");
		signUp.setBackground(Color.BLACK);
		signUp.setForeground(Color.WHITE);
		signUp.setBounds(300,355,275,35);
		signUp.addActionListener(this);
		add(signUp);
		
		
		ImageIcon iii1 = new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
		Image iii2 = iii1.getImage().getScaledInstance(850,480,Image.SCALE_DEFAULT);
		ImageIcon iii3 = new ImageIcon(iii2);
		JLabel iiimage = new JLabel(iii3);
		iiimage.setBounds(0,0,850,480);
		add(iiimage);
		
		setSize(850,450);
		setLocation(450,200);
		setLayout(null);
		
		
		
		setVisible(true);
		
	}
	
	public static void main(String[] args) {
		new Login();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		try {
			
			if(e.getSource() == signIn) {
				 Connn c = new Connn();
	             String cardno = textField.getText();
	             String pin = passwordField.getText();
	             String q = "select * from login where card_number = '"+cardno+"' and  pin = '"+pin+"'";
	             ResultSet resultSet = c.statement.executeQuery(q);
	             if (resultSet.next()){
	                 setVisible(false);
	                 new main_Class(pin);
	             }else {
	                 JOptionPane.showMessageDialog(null,"Incorrect Card Number or PIN");
	             }
				
			} else if (e.getSource() == clear) {
				textField.setText("");
				passwordField.setText("");
			} else {
				setVisible(false);
				new Signup();
			}
			
		} catch(Exception e1) {
			e1.printStackTrace();
			
		}
		
	}

}
