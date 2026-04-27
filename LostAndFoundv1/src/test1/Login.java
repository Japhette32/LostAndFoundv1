package test1;
import java.sql.*;


import javax.swing.border.EmptyBorder;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
public class Login extends JFrame  {
	private static final long serialVersionUID = 1L;
	private JTextField txtPassword;
	private JTextField txtUsername;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login window = new Login();
					window.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	Login() {
		setTitle("Login");
		LoginFrame();
	}

	/**
	 * Create the frame.
	 */
	public void LoginFrame() {
		getContentPane().setBackground(new Color(240, 240, 240));
		setTitle("Login");
		setBounds(0, 0, 1920, 1080);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(null);
		
		JPanel sidebar = new JPanel();
		sidebar.setLayout(null);
		sidebar.setBackground(new Color(17, 37, 80));
		sidebar.setBounds(0, 0, 584, 1161);
		getContentPane().add(sidebar);
		
		JLabel lblLogin = new JLabel("User Login");
		lblLogin.setForeground(new Color(203, 201, 171));
		lblLogin.setFont(new Font("Times New Roman", Font.BOLD, 70));
		lblLogin.setBounds(135, 147, 343, 101);
		sidebar.add(lblLogin);
		
		JLabel lblUsername = new JLabel("Username");
		lblUsername.setForeground(new Color(203, 201, 171));
		lblUsername.setFont(new Font("Times New Roman", Font.PLAIN, 30));
		lblUsername.setBounds(59, 296, 175, 25);
		sidebar.add(lblUsername);
		
		JLabel lblPassword = new JLabel("Password");
		lblPassword.setForeground(new Color(203, 201, 171));
		lblPassword.setFont(new Font("Times New Roman", Font.PLAIN, 30));
		lblPassword.setBounds(59, 422, 142, 33);
		sidebar.add(lblPassword);
		
		JLabel lblusericon = new JLabel("");
		lblusericon.setIcon(new ImageIcon(Login.class.getResource("/images/usericon.png")));
		lblusericon.setBounds(10, 282, 50, 50);
		sidebar.add(lblusericon);
		
		JLabel lblpasswordicon = new JLabel("");
		lblpasswordicon.setIcon(new ImageIcon(Login.class.getResource("/images/passwordicon.png")));
		lblpasswordicon.setBounds(10, 409, 50, 50);
		sidebar.add(lblpasswordicon);
		
		txtUsername = new JTextField();
		txtUsername.setBounds(10, 332, 557, 66);
		sidebar.add(txtUsername);
		txtUsername.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtUsername.setColumns(10);
		
		txtPassword = new JTextField();
		txtPassword.setBounds(10, 466, 557, 66);
		sidebar.add(txtPassword);
		txtPassword.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtPassword.setColumns(10);
		
		JButton btnLogin = new JButton("Log in");
		btnLogin.setForeground(new Color(17, 37, 80));
		btnLogin.setBackground(new Color(128, 143, 157));
		btnLogin.setSelectedIcon(null);
		btnLogin.setBounds(42, 604, 474, 78);
		sidebar.add(btnLogin);
		btnLogin.setFont(new Font("Times New Roman", Font.PLAIN, 40));
		
		JLabel lblSignUp = new JLabel("Don’t have an account yet? Sign Up");
		lblSignUp.setForeground(new Color(203, 201, 171));
		lblSignUp.setFont(new Font("Times New Roman", Font.PLAIN, 30));
		lblSignUp.setBounds(59, 791, 457, 32);
		sidebar.add(lblSignUp);
		
		JButton btnSignup = new JButton("Sign Up");
		btnSignup.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 new SignUp().setVisible(true);
				   dispose();
			}
		});
		btnSignup.setForeground(new Color(17, 37, 80));
		btnSignup.setFont(new Font("Times New Roman", Font.PLAIN, 40));
		btnSignup.setBackground(new Color(128, 143, 157));
		btnSignup.setBounds(42, 834, 474, 78);
		sidebar.add(btnSignup);
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				LoginProcess(txtUsername.getText(), txtPassword.getText());
			}
		});
		
		JList list = new JList();
		list.setBounds(72, 197, 1, 1);
		getContentPane().add(list);
		
		JLabel lblbackgorund = new JLabel("");
		lblbackgorund.setIcon(new ImageIcon(Login.class.getResource("/images/bglogin.png")));
		lblbackgorund.setBounds(10, -20, 1920, 1080);
		getContentPane().add(lblbackgorund);
		

	}
	

	 public void LoginProcess(String username, String password) {
			try {
				 Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3307/lostandfound","root", "1234");
				 Statement stmt = conn.createStatement();
				 String query = "SELECT PersonId FROM person WHERE PersonName = '" + username + "' AND PersonPassword = '" + password + "'";
		  ResultSet rs = stmt.executeQuery(query);
		  if (rs.next()) {
			  int personId = rs.getInt("PersonId"); 
			  AddItem additemWindow = new AddItem(personId); 
			  additemWindow.setVisible(true);
			  dispose();
		  } else {
			  JOptionPane.showMessageDialog(null, "Invalid username or password");
		  }
		}
		catch (SQLException e) {
	     e.printStackTrace();
		}
}
}
