import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JCheckBox;
import javax.swing.JRadioButton;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class Assigment2 {
	public static void  clearForm(
JTextField txt1, 
JTextField txt2, JTextField txt3, ButtonGroup group, JCheckBox c1, JCheckBox c2, JCheckBox c3
	 ){
				txt1.setText("");
				txt2.setText("");
				txt3.setText("");
				group.clearSelection();
				c1.setSelected(false);
				c2.setSelected(false);
				c3.setSelected(false);
	 }
	public static void main(String[] args) {
		JTextField txt1, txt2, txt3;
		JLabel l1, l2, l3, l4;
		JRadioButton f1, f2;
		ButtonGroup group;
		JCheckBox c1, c2, c3;
		JButton submit, clear;

		JFrame f = new JFrame("Student form");
		f.setSize(400, 400);
		f.setLayout(null);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		l1 = new JLabel("Name : ");
		l1.setBounds(50, 50, 150, 25);
		f.add(l1);

		txt1 = new JTextField();
		txt1.setBounds(200, 50, 200, 30);
		f.add(txt1);

		l2 = new JLabel("Address :");
		l2.setBounds(50, 100, 150, 25);
		f.add(l2);

		txt2 = new JTextField();
		txt2.setBounds(200, 100, 200, 30);
		f.add(txt2);

		l3 = new JLabel("Phone :");
		l3.setBounds(50, 150, 150, 25);
		f.add(l3);

		txt3 = new JTextField();
		txt3.setBounds(200, 150, 200, 30);
		f.add(txt3);

		l4 = new JLabel("Faculty :");
		l4.setBounds(50, 200, 150, 25);
		f.add(l4);

		f1 = new JRadioButton("Humanities");
		f1.setBounds(200, 200, 150, 25);
		f.add(f1);

		f2 = new JRadioButton("Science");
		f2.setBounds(400, 200, 150, 25);
		f.add(f2);

		group = new ButtonGroup();

		group.add(f1);
		group.add(f2);

		l4 = new JLabel("Hobbies :");
		l4.setBounds(50, 250, 150, 25);
		f.add(l4);

		c1 = new JCheckBox("Football");
		c1.setBounds(200, 250, 150, 25);
		f.add(c1);

		c2 = new JCheckBox("Basketball");
		c2.setBounds(200, 290, 150, 25);
		f.add(c2);

		c3 = new JCheckBox("Cricket");
		c3.setBounds(200, 330, 150, 25);
		f.add(c3);

		submit = new JButton("Submit");
		submit.setBounds(100, 360, 150, 25);
		f.add(submit);

		clear = new JButton("Clear");
		clear.setBounds(300, 360, 150, 25);
		f.add(clear);

		// event handling for clear buttton

    

		clear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clearForm(txt1, txt2, txt3, group, c1, c2, c3);
   
			}
		});

		// event handling for submit button

		submit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				String name = txt1.getText();
				String address = txt2.getText();
				String Phone = txt3.getText();
				String faculty = "";
				String hobbies = "";
				String url = "jdbc:mysql://localhost:3306/java_bca6th";
				String qery = "INSERT INTO student(name,address,phone,faculty,hobbies) VALUES(?,?,?,?,?)";
				if (f1.isSelected()) {
					faculty = "Humanities";

				} else if (f2.isSelected()) {
					faculty = "Science";
				} else {
					JOptionPane.showMessageDialog(f, "Please select a faculty");
					return;
				}

				if (c1.isSelected()) {
					hobbies += "Football";
				}
				if (c2.isSelected()) {
					hobbies += "Basketball";
				}
				if (c3.isSelected()) {
					hobbies += "Cricket";
				} 
				if(hobbies.isEmpty()) {
					JOptionPane.showMessageDialog(f, "Please select a hobby");
					return;
				}

				try {
					Class.forName("com.mysql.cj.jdbc.Driver");

					Connection con = DriverManager.getConnection(url, "root", "");
					PreparedStatement ps = con.prepareStatement(qery);
					ps.setString(1, name);
					ps.setString(2, address);
					ps.setString(3, Phone);
					ps.setString(4, faculty);
					ps.setString(5, hobbies);
					ps.executeUpdate();
					JOptionPane.showMessageDialog(f, "Record Inserted Successfully!");
					clearForm(txt1, txt2, txt3, group, c1, c2, c3);
					ps.close();
					con.close();
				} catch (SQLException | ClassNotFoundException ex) {
					ex.printStackTrace();
				}
			}
		});
		f.setVisible(true);

	}
}
