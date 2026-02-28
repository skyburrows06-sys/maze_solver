package Buttons;
import Menus.EndMenu;
import Menus.LoadMazeMenu;
import Menus.StartMenu;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class LoadMazeButton extends JPanel implements MouseListener
{
	//this establised the sprites of the object as global variables
	StartMenu m;
	EndMenu em;
	JLabel unselected = new JLabel(new ImageIcon("src\\Images\\LOAD_MAZE_BUTTON.png"));
	JLabel selected = new JLabel(new ImageIcon("src\\Images\\LOAD_MAZE_BUTTON_SELECTED.png"));
	
	public LoadMazeButton(int posX, int posY, int h, int w, StartMenu m, EndMenu em)
	{
		/*
		 This class acts as a button that, when pressed, will close the menu that
		 contained it and open the load maze menu.
		 To make this more obvious it highlights when the mouse hovers over it.
		 */
		
		//this establishes the positioning and visual elements of the object
		this.m = m;
		this.em = em;
		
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
		//this disposes of the menu and creates a new load menu screen
		new LoadMazeMenu();
		if(em == null)
		{
			m.dispose();
		}
		else
		{
			em.dispose();
		}
	}
	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		//this alters the position of the sprites, making the selected sprite visible
		unselected.setLocation(0,55);
		selected.setLocation(0,0);
	}
	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		//this alters the position of the sprites, making the unselected sprite visible
		unselected.setLocation(0,0);
		selected.setLocation(0,55);
	}
}