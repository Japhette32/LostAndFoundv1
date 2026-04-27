package test1;

import java.awt.event.ActionEvent;
import java.io.*;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.border.EmptyBorder;
import javax.swing.*;
import java.awt.Font;
public class AddItem extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtItemName;
	private JTextField txtItemDescription;
	private JTextField txtPlaceFound;
	private JComboBox<String> cbmtimeFound;
	private int personId = -1;
	private JLabel lblMissingItem;
	private JLabel lblItemName;
	private JLabel lblItemDescription;
	private JLabel lblPlaceFound;
	private JLabel lblTimeFound;
	private JLabel lblUploadImage;
	private String imagepath = "";
	private String itemName;
	private String itemDescription;
	private String timeFound;
	private String placeFound;
	AddItem(int personId) {
		setTitle("Add Item");
		this.personId = personId;
		AddItemFrame();
	}
	public void AddItemFrame() {
		contentPane = new JPanel();
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 515, 475);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton addItembtn = new JButton("Add Item");
		addItembtn.setFont(new Font("Tahoma", Font.PLAIN, 15));
		addItembtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				itemName = txtItemName.getText().trim();
				itemDescription = txtItemDescription.getText().trim();
				timeFound = (String) cbmtimeFound.getSelectedItem();
				placeFound = txtPlaceFound.getText().trim();
				if (itemName.isEmpty() ||itemDescription.isEmpty() ||timeFound.isEmpty() ||placeFound.isEmpty()) {
					JOptionPane.showMessageDialog(contentPane, "Please fill in all the fields");
			} else {
				addItemProcess(itemName,personId,itemDescription,timeFound,placeFound,imagepath
						);
			}
			}
		});
		addItembtn.setBounds(147, 367, 184, 40);
		contentPane.add(addItembtn);
		
		txtItemName = new JTextField();
		txtItemName.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtItemName.setBounds(30, 59, 429, 27);
		contentPane.add(txtItemName);
		txtItemName.setColumns(10);
		
		txtItemDescription = new JTextField();
		txtItemDescription.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtItemDescription.setColumns(10);
		txtItemDescription.setBounds(30, 128, 429, 27);
		contentPane.add(txtItemDescription);
		
		txtPlaceFound = new JTextField();
		txtPlaceFound.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtPlaceFound.setColumns(10);
		txtPlaceFound.setBounds(30, 191, 429, 27);
		contentPane.add(txtPlaceFound);
		
	    cbmtimeFound = new JComboBox();
	    cbmtimeFound.setFont(new Font("Tahoma", Font.PLAIN, 15));
		cbmtimeFound.setModel(new DefaultComboBoxModel(new String[] {"00:00", "01:00", "02:00", "03:00", "04:00", "05:00", "06:00", "07:00", "08:00", "09:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00", "16:00", "17:00", "18:00", "19:00", "20:00", "21:00", "22:00", "23:00"}));
		cbmtimeFound.setBounds(30, 254, 429, 27);
		contentPane.add(cbmtimeFound);
		
		lblMissingItem = new JLabel("Add Missing Item");
		lblMissingItem.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblMissingItem.setBounds(182, 11, 134, 27);
		contentPane.add(lblMissingItem);
		
		lblItemName = new JLabel("Item Name\r\n");
		lblItemName.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblItemName.setBounds(30, 35, 86, 20);
		contentPane.add(lblItemName);
		
		lblItemDescription = new JLabel("Item Description\r\n");
		lblItemDescription.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblItemDescription.setBounds(30, 97, 121, 20);
		contentPane.add(lblItemDescription);
		
		lblPlaceFound = new JLabel("Place Found\r\n");
		lblPlaceFound.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblPlaceFound.setBounds(30, 166, 86, 14);
		contentPane.add(lblPlaceFound);
		
		lblTimeFound = new JLabel("Time Found");
		lblTimeFound.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblTimeFound.setBounds(30, 229, 86, 14);
		contentPane.add(lblTimeFound);
		
		lblUploadImage = new JLabel("Upload Image");
		lblUploadImage.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblUploadImage.setBounds(30, 292, 121, 14);
		contentPane.add(lblUploadImage);
		
		JButton btnUpload = new JButton("Upload Image");
		btnUpload.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser chooser = new JFileChooser();
				int result = chooser.showOpenDialog(null);
				if (result == JFileChooser.APPROVE_OPTION) {
					File image = chooser.getSelectedFile();
					imagepath = image.getAbsolutePath();
					JOptionPane.showMessageDialog(null, "Selected: " + imagepath);
				}
			}
		});
		btnUpload.setBounds(30, 317, 121, 27);
		contentPane.add(btnUpload);
	}
	
       public void addItemProcess (String name, int PersonId, String desc, String time, String place, String itemImage) {
		try {
			 Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3307/lostandfound","root", "1234");
			 Statement stmt = conn.createStatement();
			
			 String query = "INSERT INTO items(ItemName, PersonId, ItemDescription, TimeFound, PlaceFound, ItemImage) VALUES "
                     + "('" + name + "', " + PersonId + ", '" + desc + "', '" + time + "', '" + place + "' , '" + itemImage + "')";
			 
	  int rows = stmt.executeUpdate(query);
	  if (rows >= 1) {
		  JOptionPane.showMessageDialog(contentPane, "Your found item has been succesfully\r\n"
		  		+ "uploaded!\n\n Kindly wait for further verification prior\r\n"
		  		+ "to its upload on the Lost and Found\r\n"
		  		+ "website.\n\n Thank you for your honesty!");
	  } else {
		  JOptionPane.showMessageDialog(contentPane, "Item Upload Error");
	  }
	  
	}
	catch (SQLException e) {
        e.printStackTrace();
	}
 }
}


