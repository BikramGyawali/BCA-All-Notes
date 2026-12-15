
// package LayoutManager;
import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.GridLayout;

public class GridLayoutExample {
	public static void main(String[] args) {

		JFrame f1 = new JFrame();

		f1.setLayout(new GridLayout(2, 2, 2, 2));

		// JLabel lb = new JLabel("Welcome to Java 1");

		JButton b1 = new JButton("Button 1");
		JButton b2 = new JButton("Button 2");
		JButton b3 = new JButton("Button 3");
		JButton b4 = new JButton("Button 4");

		// f1.add(lb);
		f1.add(b1);
		f1.add(b2);
		f1.add(b3);
		f1.add(b4);

		f1.setSize(400, 300);
		f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f1.setVisible(true);
	}
}
