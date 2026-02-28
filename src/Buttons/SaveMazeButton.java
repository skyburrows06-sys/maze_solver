package Buttons;
import Menus.EndMenu;
import Menus.SaveMazeMenu;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class SaveMazeButton extends JPanel implements MouseListener
{
	EndMenu m;
	
	//creates the pannel sprites
	JLabel unselected = new JLabel(new ImageIcon("src\\Images\\SAVE_MAZE_BUTTON.png"));
	JLabel selected = new JLabel(new ImageIcon("src\\Images\\SAVE_MAZE_BUTTON_SELECTED.png"));
	
	public SaveMazeButton(int posX, int posY, int h, int w, EndMenu m)
	{
		/*
		 This class acts as a button that opens the save maze menu when pressed.
		 To make this more obvious it highlights when the mouse hovers over it.
		 */
		
		//sets essential variables for the class
		this.m = m;
		
		this.setLayout(new BorderLayout());
		this.setBounds(posX, posY, w, h);
		this.setBackground(Color.black);
		this.addMouseListener(this);
		
		this.add(unselected,BorderLayout.EAST);
		this.add(selected, BorderLayout.WEST);
		
		this.setVisible(true);
	}
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
	}
	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		//opens the save maze menu and disposes of the end menu
		new SaveMazeMenu(m.cellArr, m.width, m.height, m);
		m.dispose();
	}
	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		//switches the selected spirte to the visible position
		unselected.setLocation(0,55);
		selected.setLocation(0,0);
	}
	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		//switches the unselected spirte to the visible position
		unselected.setLocation(0,0);
		selected.setLocation(0,55);
	}
}