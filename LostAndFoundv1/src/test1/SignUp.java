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

public class SignUp extends JFrame {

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
					SignUp window = new SignUp();
					window.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public SignUp() {
        setTitle("Sign Up");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
					initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	
	private void initialize() {
		getContentPane().setBackground(new Color(240, 240, 240));
		setTitle("Sign Up");
		setBounds(0, 0, 1920, 1080);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(null);
		
		JPanel sidebar = new JPanel();
		sidebar.setBackground(new Color(17, 37, 80));
		sidebar.setBounds(0, 0, 584, 1161);
		getContentPane().add(sidebar);
		sidebar.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("User Sign Up");
		lblNewLabel.setForeground(new Color(203, 201, 171));
		lblNewLabel.setBounds(76, 107, 426, 101);
		sidebar.add(lblNewLabel);
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 70));
		
		JLabel lblUsername = new JLabel("Username");
		lblUsername.setBounds(59, 281, 175, 25);
		sidebar.add(lblUsername);
		lblUsername.setFont(new Font("Times New Roman", Font.PLAIN, 30));
		lblUsername.setForeground(new Color(203, 201, 171));
		
		txtUsername = new JTextField();
		txtUsername.setBounds(10, 317, 557, 66);
		sidebar.add(txtUsername);
		txtUsername.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtUsername.setColumns(10);
		
		JLabel lblPassword = new JLabel("Password");
		lblPassword.setBounds(52, 421, 142, 33);
		sidebar.add(lblPassword);
		lblPassword.setFont(new Font("Times New Roman", Font.PLAIN, 30));
		lblPassword.setForeground(new Color(203, 201, 171));
		
		txtPassword = new JTextField();
		txtPassword.setBounds(10, 456, 557, 66);
		sidebar.add(txtPassword);
		txtPassword.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtPassword.setColumns(10);
		
		JLabel lblConfirmpassword = new JLabel("Confirm Password");
		lblConfirmpassword.setBackground(new Color(255, 255, 206));
		lblConfirmpassword.setBounds(52, 566, 297, 33);
		sidebar.add(lblConfirmpassword);
		lblConfirmpassword.setFont(new Font("Times New Roman", Font.PLAIN, 30));
		lblConfirmpassword.setForeground(new Color(203, 201, 171));
		
		txtConfirmPassword = new JTextField();
		txtConfirmPassword.setBounds(10, 602, 557, 66);
		sidebar.add(txtConfirmPassword);
		txtConfirmPassword.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtConfirmPassword.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Already have an account? Login");
		lblNewLabel_1.setForeground(new Color(203, 201, 171));
		lblNewLabel_1.setBounds(98, 866, 393, 32);
		sidebar.add(lblNewLabel_1);
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 30));
		
		toLogin = new JButton("Login");
		toLogin.setBackground(new Color(128, 143, 157));
		toLogin.setForeground(new Color(17, 37, 80));
		toLogin.setFont(new Font("Times New Roman", Font.PLAIN, 40));
		toLogin.setBounds(52, 909, 474, 78);
		sidebar.add(toLogin);
		
		JButton btnCreateAcc = new JButton("Sign Up");
		btnCreateAcc.setForeground(new Color(17, 37, 80));
		btnCreateAcc.setBackground(new Color(128, 143, 157));
		btnCreateAcc.setBounds(64, 719, 449, 66);
		sidebar.add(btnCreateAcc);
		btnCreateAcc.setFont(new Font("Times New Roman", Font.PLAIN, 40));
		
		JLabel lblusericon = new JLabel("");
		lblusericon.setIcon(new ImageIcon(SignUp.class.getResource("/images/usericon.png")));
		lblusericon.setBounds(10, 271, 50, 50);
		sidebar.add(lblusericon);
		
		JLabel lblpasswordicon = new JLabel("");
		lblpasswordicon.setIcon(new ImageIcon(SignUp.class.getResource("/images/passwordicon.png")));
		lblpasswordicon.setBounds(10, 409, 50, 50);
		sidebar.add(lblpasswordicon);
		
		JLabel lblpasswordicon_1 = new JLabel("");
		lblpasswordicon_1.setIcon(new ImageIcon(SignUp.class.getResource("/images/passwordicon.png")));
		lblpasswordicon_1.setBounds(10, 553, 50, 50);
		sidebar.add(lblpasswordicon_1);
		btnCreateAcc.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				  username = txtUsername.getText();
			      password = txtPassword.getText();
			      password1 = txtConfirmPassword.getText();
			      SignUpProcess(txtUsername.getText(),txtPassword.getText());
			}
		});
		toLogin.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
			       new Login().setVisible(true);
				   dispose();
			}
		});
		
		JLabel lblbackgorund = new JLabel("");
		lblbackgorund.setIcon(new ImageIcon(SignUp.class.getResource("/images/bglogin.png")));
		lblbackgorund.setBounds(0, 0,1920, 1080);
		getContentPane().add(lblbackgorund);
	}

   public void SignUpProcess(String personName, String personPassword) {
	try {
		 Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3307/lostandfound","root", "1234");
		 Statement stmt = conn.createStatement();
		 
		 if (password.equals(password1)) {
			 String query = "INSERT INTO person (PersonName, PersonPassword) VALUES "
		     + " ('"+ personName + "', '" + personPassword +  "');";
			   stmt.executeUpdate(query);
		       new Login().setVisible(true);
			   dispose(); 
		} else {
			JOptionPane.showMessageDialog(null, "Invalid Username/Password");
		}
}
catch (SQLException e) {
    e.printStackTrace();
}
	
}
   }