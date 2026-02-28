package Buttons;
import Menus.NewMazeMenu;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class FinishButton extends JPanel implements MouseListener{

	NewMazeMenu menu;
	JLabel unselected = new JLabel(new ImageIcon("src\\Images\\finish_button.png"));
	JLabel selected = new JLabel(new ImageIcon("src\\Images\\finish_button_selected.png"));
	
	public FinishButton(int x, int y, int w, int h, NewMazeMenu menu)
	{
		/*
		 this class acts as a button that, when pressed, will close the
		 maze definition menu, then will open the maze creation menu.
		 To make this more obvious it highlights when the mouse hovers over it.
		 */
		
		//this defiens the crucial properties of this object
		this.menu = menu;
		
		this.setLayout(new BorderLayout());
		this.setBounds(x, y, w, h);
		this.addMouseListener(this);
		this.setBackground(new Color(255,255,255,0));
		
		this.add(unselected,BorderLayout.EAST);
		this.add(selected, BorderLayout.WEST);
		
		this.setVisible(true);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		//when this object is pressed, it will run the Finalise() method
		//creating a new maze by the dimensions specified in the maze creation menu
		menu.Finalise();
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		unselected.setLocation(0,55);
		selected.setLocation(0,0);
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		unselected.setLocation(0,0);
		selected.setLocation(0,55);
		
	}
}
