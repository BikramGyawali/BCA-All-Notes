

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CalculatorDatabase {

	public static void main(String[] args) {

		JTextField txt1, txt2, result;
		JLabel l1, l2, l3;
		JButton add, sub, mul, div, save;

		JFrame f = new JFrame("Calculator with Database Connection");

		f.setSize(400, 400);
		f.setLayout(null);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setLocationRelativeTo(null);

		// First Number
		l1 = new JLabel("First Number :");
		l1.setBounds(50, 50, 150, 25);
		f.add(l1);

		txt1 = new JTextField();
		txt1.setBounds(220, 50, 130, 25);
		f.add(txt1);

		// Second Number
		l2 = new JLabel("Second Number :");
		l2.setBounds(50, 100, 150, 25);
		f.add(l2);

		txt2 = new JTextField();
		txt2.setBounds(220, 100, 130, 25);
		f.add(txt2);

		// Result
		l3 = new JLabel("Result :");
		l3.setBounds(50, 150, 150, 25);
		f.add(l3);

		result = new JTextField();
		result.setBounds(220, 150, 130, 25);
		result.setEditable(false);
		f.add(result);

		// Addition Button
		add = new JButton("+");
		add.setBounds(30, 210, 60, 40);
		f.add(add);

		// Subtraction Button
		sub = new JButton("-");
		sub.setBounds(110, 210, 60, 40);
		f.add(sub);

		// Multiplication Button
		mul = new JButton("*");
		mul.setBounds(190, 210, 60, 40);
		f.add(mul);

		// Division Button
		div = new JButton("/");
		div.setBounds(270, 210, 60, 40);
		f.add(div);

		// Save Button
		save = new JButton("Save");
		save.setBounds(140, 280, 100, 40);
		f.add(save);

		// Addition
		add.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				try {
					int a = Integer.parseInt(txt1.getText());
					int b = Integer.parseInt(txt2.getText());

					int c = a + b;

					result.setText(Integer.toString(c));

				} catch (NumberFormatException e1) {
					result.setText("Invalid numbers");
				}
			}
		});

		// Subtraction
		sub.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				try {
					int a = Integer.parseInt(txt1.getText());
					int b = Integer.parseInt(txt2.getText());

					int c = a - b;

					result.setText(Integer.toString(c));

				} catch (NumberFormatException e1) {
					result.setText("Invalid numbers");
				}
			}
		});

		// Multiplication
		mul.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				try {
					int a = Integer.parseInt(txt1.getText());
					int b = Integer.parseInt(txt2.getText());

					int c = a * b;

					result.setText(Integer.toString(c));

				} catch (NumberFormatException e1) {
					result.setText("Invalid numbers");
				}
			}
		});

		// Division
		div.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				try {
					int a = Integer.parseInt(txt1.getText());
					int b = Integer.parseInt(txt2.getText());

					if (b == 0) {
						result.setText("Cannot divide by zero");
						return;
					}

					float c = (float) a / b;

					result.setText(Float.toString(c));

				} catch (NumberFormatException e1) {
					result.setText("Invalid numbers");
				}
			}
		});

		// Database Connection and Save
		save.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				String a = txt1.getText();
				String b = txt2.getText();
				String c = result.getText();

				String url = "jdbc:mysql://localhost:3306/java_bca6th";

				String query = "INSERT INTO calculator(first_number, second_number, result) VALUES (?, ?, ?)";

				try {

					// Load MySQL JDBC Driver
					Class.forName("com.mysql.cj.jdbc.Driver");

					// Establish Database Connection
					try (
							Connection con = DriverManager.getConnection(url, "root", "");
							PreparedStatement pstmt = con.prepareStatement(query)) {

						System.out.println("Database Connected Successfully!");

						
						pstmt.setInt(1, Integer.parseInt(a));
						pstmt.setInt(2, Integer.parseInt(b));
						pstmt.setDouble(3, Double.parseDouble(c));

						// Execute INSERT query
						pstmt.executeUpdate();

						System.out.println("Record Inserted Successfully!");

						javax.swing.JOptionPane.showMessageDialog(
								f,
								"Record Saved Successfully!");
					}

				} catch (ClassNotFoundException | SQLException er) {

					er.printStackTrace();

					javax.swing.JOptionPane.showMessageDialog(
							f,
							"Database Error: " + er.getMessage());

				} catch (NumberFormatException er) {

					javax.swing.JOptionPane.showMessageDialog(
							f,
							"Please calculate first and enter valid numbers.");
				}
			}
		});

		// Display JFrame
		f.setVisible(true);
	}
}
