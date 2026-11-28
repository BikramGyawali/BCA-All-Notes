package Application;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator {
	public static void main(String[] args) {
		JButton add, sub, mul, div;
		JTextField text1, text2, text3;
		JFrame f1 = new JFrame();
		f1.setLayout(new GridLayout(5, 2, 2, 2));
		f1.setSize(400, 400);

		f1.add(new JLabel("First Number"));
		text1 = new JTextField();
		f1.add(text1);

		f1.add(new JLabel("Second Number"));
		text2 = new JTextField();
		f1.add(text2);

		f1.add(new JLabel("Result"));
		text3 = new JTextField();
		f1.add(text3);

		JPanel p1 = new JPanel(new GridLayout(1, 4, 5, 5));
		add = new JButton("+");
		f1.add(add);
		sub = new JButton("-");
		f1.add(sub);
		mul = new JButton("*");
		f1.add(mul);
		div = new JButton("/");
		f1.add(div);

		f1.add(new JLabel("Operation"));
		f1.add(p1);

		add.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int a = Integer.parseInt(text1.getText());
				int b = Integer.parseInt(text2.getText());
				int c = a + b;
				text3.setText("a + b=" + Integer.toString(c));
			}
		});

		f1.setVisible(true);
	}
}
