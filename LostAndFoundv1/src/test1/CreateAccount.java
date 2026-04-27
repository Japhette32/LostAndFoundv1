package test1;

import java.sql.*;

import javax.swing.border.EmptyBorder;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.border.TitledBorder;
import javax.swing.border.BevelBorder;
import javax.swing.border.SoftBevelBorder;

public class CreateAccount extends JFrame {

	private JFrame frmSignUp;
	private JTextField txtUsername;
	private JTextField txtPassword;
	private JButton toLogin;
	private JTextField txtConfirmPassword;
	private String username;
	private String password;
	private String password1;

	/**
	 * Launch the application.	
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CreateAccount window = new CreateAccount();
					window.frmSignUp.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public CreateAccount() {
					initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	
	private void initialize() {
		frmSignUp = new JFrame();
		frmSignUp.getContentPane().setBackground(new Color(240, 240, 240));
		frmSignUp.setTitle("Sign Up");
		frmSignUp.setBounds(0, 0, 1920, 1200);
		frmSignUp.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frmSignUp.getContentPane().setLayout(null);
		
		JPanel sidebar = new JPanel();
		sidebar.setBackground(new Color(17, 37, 80));
		sidebar.setBounds(0, 0, 660, 1161);
		frmSignUp.getContentPane().add(sidebar);
		sidebar.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("User Sign Up");
		lblNewLabel.setForeground(new Color(203, 201, 171));
		lblNewLabel.setBounds(121, 107, 426, 101);
		sidebar.add(lblNewLabel);
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 70));
		
		JLabel lblUsername = new JLabel("Username");
		lblUsername.setBounds(39, 280, 175, 25);
		sidebar.add(lblUsername);
		lblUsername.setFont(new Font("Times New Roman", Font.PLAIN, 30));
		lblUsername.setForeground(new Color(203, 201, 171));
		
		txtUsername = new JTextField();
		txtUsername.setBounds(39, 316, 539, 66);
		sidebar.add(txtUsername);
		txtUsername.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtUsername.setColumns(10);
		
		JLabel lblPassword = new JLabel("Password");
		lblPassword.setBounds(39, 412, 142, 33);
		sidebar.add(lblPassword);
		lblPassword.setFont(new Font("Times New Roman", Font.PLAIN, 30));
		lblPassword.setForeground(new Color(203, 201, 171));
		
		txtPassword = new JTextField();
		txtPassword.setBounds(39, 456, 539, 66);
		sidebar.add(txtPassword);
		txtPassword.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtPassword.setColumns(10);
		
		JLabel lblConfirmpassword = new JLabel("Confirm Password");
		lblConfirmpassword.setBackground(new Color(255, 255, 206));
		lblConfirmpassword.setBounds(43, 533, 297, 33);
		sidebar.add(lblConfirmpassword);
		lblConfirmpassword.setFont(new Font("Times New Roman", Font.PLAIN, 30));
		lblConfirmpassword.setForeground(new Color(203, 201, 171));
		
		txtConfirmPassword = new JTextField();
		txtConfirmPassword.setBounds(39, 577, 539, 66);
		sidebar.add(txtConfirmPassword);
		txtConfirmPassword.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtConfirmPassword.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Already have an account? Login");
		lblNewLabel_1.setForeground(new Color(203, 201, 171));
		lblNewLabel_1.setBounds(98, 878, 449, 32);
		sidebar.add(lblNewLabel_1);
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 30));
		
		toLogin = new JButton("Login");
		toLogin.setBackground(new Color(128, 143, 157));
		toLogin.setForeground(new Color(17, 37, 80));
		toLogin.setFont(new Font("Tahoma", Font.PLAIN, 40));
		toLogin.setBounds(73, 920, 474, 78);
		sidebar.add(toLogin);
		
		JButton btnCreateAcc = new JButton("Sign Up");
		btnCreateAcc.setForeground(new Color(17, 37, 80));
		btnCreateAcc.setBackground(new Color(128, 143, 157));
		btnCreateAcc.setBounds(87, 693, 449, 66);
		sidebar.add(btnCreateAcc);
		btnCreateAcc.setFont(new Font("Tahoma", Font.PLAIN, 40));
		btnCreateAcc.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				  username = txtUsername.getText();
			      password = txtPassword.getText();
			      password1 = txtConfirmPassword.getText();
			      CreateAccountProcess(txtUsername.getText(),txtPassword.getText());
			}
		});
		toLogin.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
			       Login login = new Login();
			       login.setVisible(true);
				   frmSignUp.dispose();
			}
		});
		
		JLabel lblWelcome = new JLabel("platform for reconnecting lost belongings. Please log in to");
		lblWelcome.setForeground(new Color(206, 204, 176));
		lblWelcome.setToolTipText("");
		lblWelcome.setFont(new Font("Times New Roman", Font.ITALIC, 45));
		lblWelcome.setBounds(690, 58, 1204, 98);
		frmSignUp.getContentPane().add(lblWelcome);
		
		JLabel lblWelcome_1 = new JLabel("Welcome to the Lost and Found System — your trusted\r\n");
		lblWelcome_1.setForeground(new Color(206, 204, 176));
		lblWelcome_1.setFont(new Font("Times New Roman", Font.ITALIC, 45));
		lblWelcome_1.setBounds(690, 11, 1204, 72);
		frmSignUp.getContentPane().add(lblWelcome_1);
		
		JLabel lblNewLabel_2 = new JLabel("securely report, track, and recover items with ease and");
		lblNewLabel_2.setForeground(new Color(206, 204, 176));
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.ITALIC, 45));
		lblNewLabel_2.setBounds(690, 142, 1138, 54);
		frmSignUp.getContentPane().add(lblNewLabel_2);
		
		JLabel lblNewLabel_2_1 = new JLabel("efficiency.");
		lblNewLabel_2_1.setForeground(new Color(206, 204, 176));
		lblNewLabel_2_1.setFont(new Font("Times New Roman", Font.ITALIC, 45));
		lblNewLabel_2_1.setBounds(690, 207, 1138, 54);
		frmSignUp.getContentPane().add(lblNewLabel_2_1);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("C:\\Users\\japhe\\Downloads\\LOAF SYSTEM(2).png"));
		lblNewLabel_3.setBounds(0, 0,1920, 1200);
		frmSignUp.getContentPane().add(lblNewLabel_3);
	}

   public void CreateAccountProcess(String personName, String personPassword) {
	try {
		 Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3307/lostandfound","root", "1234");
		 Statement stmt = conn.createStatement();
		 
		 if (password.equals(password1)) {
			 String query = "INSERT INTO person (PersonName, PersonPassword) VALUES "
		     + " ('"+ personName + "', '" + personPassword +  "');";
			   stmt.executeUpdate(query);
		       Login login = new Login();
		       login.setVisible(true);
			   frmSignUp.dispose(); 
		} else {
			JOptionPane.showMessageDialog(null, "Invalid Username/Password");
		}
}
catch (SQLException e) {
    e.printStackTrace();
}
	
}
   }