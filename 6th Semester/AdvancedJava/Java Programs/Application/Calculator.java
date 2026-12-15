
package Application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator {
	public static void main(String[] args) {
		JTextField txt1, txt2, result;
		JLabel l1, l2, l3;
		JButton add, sub, mul, div;

		JFrame f = new JFrame("Calculator");
		f.setSize(400, 400);

		l1 = new JLabel("First Number :");
		// syntax of setBounds(x-axis,y-axis,height,width)
		l1.setBounds(50, 50, 150, 25);
		f.add(l1);

		// textfield
		txt1 = new JTextField();
		txt1.setBounds(220, 50, 130, 25);
		f.add(txt1);
		// second number

		l2 = new JLabel("Second Number :");
		l2.setBounds(50, 100, 150, 25);
		f.add(l2);
		txt2 = new JTextField();
		txt2.setBounds(220, 100, 130, 25);
		f.add(txt2);

		l3 = new JLabel("Result :");
		l3.setBounds(50, 150, 150, 25);
		f.add(l3);

		result = new JTextField();
		result.setBounds(220, 150, 130, 25);
		f.add(result);

		add = new JButton("+");
		add.setBounds(50, 230, 60, 40);
		f.add(add);

		sub = new JButton("-");
		sub.setBounds(125, 230, 60, 40);
		f.add(sub);

		mul = new JButton("*");
		mul.setBounds(200, 230, 60, 40);
		f.add(mul);

		div = new JButton("%");
		div.setBounds(275, 230, 60, 40);
		f.add(div);
		// for add

		add.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int a = Integer.parseInt(txt1.getText());
				int b = Integer.parseInt(txt2.getText());
				int c = a + b;
				result.setText("a + b =" + Integer.toString(c));
			}
		});

		// for sub

		sub.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int a = Integer.parseInt(txt1.getText());
				int b = Integer.parseInt(txt2.getText());
				int c = a - b;
				result.setText("a-b = " + Integer.toString(c));
			}
		});

		// for mul

		mul.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int a = Integer.parseInt(txt1.getText());
				int b = Integer.parseInt(txt2.getText());
				int c = a * b;

				result.setText("a*b = " + Integer.toString(c));
			}
		});

		// divide

		div.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				try {

					int a = Integer.parseInt(txt1.getText());
					int b = Integer.parseInt(txt2.getText());

					float c = (float) a / b;

					result.setText("a % b = " + Float.toString(c));
				} catch (Exception e1) {

					result.setText("canot divide by zero");
				}
			}
		});

		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setLayout(null);
		f.setVisible(true);
	}
}
