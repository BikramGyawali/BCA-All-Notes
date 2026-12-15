import javax.swing.*;

public class JMenuDemo {
	public static void main(String[] args) {
		JFrame f = new JFrame("frame with menu");
		JMenuBar mb = new JMenuBar();
		f.setJMenuBar(mb);
		JMenu mf = new JMenu("File");
		JMenu me = new JMenu("Edit");
		JMenu ms = new JMenu("Search");
		mb.add(mf);
		mb.add(me);
		mb.add(ms);
		JMenuItem mn = new JMenuItem("New");
		JMenuItem mc = new JMenuItem("close");
		JMenuItem mSave = new JMenuItem("Save");
		JMenuItem mExit = new JMenuItem("Exit");
		mf.add(mn);
		mf.add(mc);
		mf.add(mSave);
		me.add(mExit);
		f.setVisible(true);
		f.setSize(400, 400);
	}
}