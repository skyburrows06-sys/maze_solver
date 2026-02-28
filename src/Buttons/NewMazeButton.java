package Buttons;
import Menus.EndMenu;
import Menus.NewMazeMenu;
import Menus.StartMenu;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class NewMazeButton extends JPanel implements MouseListener
{
	int h;
	int w;
	EndMenu em;
	StartMenu m;
	
	//creates the sprites for the pannel
	JLabel unselected = new JLabel(new ImageIcon("src\\Images\\NEW_MAZE_BUTTON.png"));
	JLabel selected = new JLabel(new ImageIcon("src\\Images\\NEW_MAZE_BUTTON_SELECTED.png"));
	
	public NewMazeButton(int posx, int posy, int h, int w, StartMenu m, EndMenu em)
	{
		/*
		 this class acts as a button that, when pressed, will open the new
		 maze creation menu. To make this more obvious it highlights when
		 the mouse hovers over it.
		 */
		
		//sets essential variables for teh class
		this.h = h;
		this.w = w;
		this.m = m;
		this.em = em;
		
		this.setLayout(new BorderLayout());
		this.setBounds(posx, posy, w, h);
		this.setBackground(Color.black);
		this.addMouseListener(this);
		
		//adds sprites for the pannel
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
		//disposes of teh previously open window
		new NewMazeMenu();
		if(em != null)
		{
			em.dispose();
		}
		else
		{
			m.dispose();
		}
	}
	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		//sets the selected sprite to the visible position
		unselected.setLocation(0,55);
		selected.setLocation(0,0);
	}
	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		//sets the unselected sprite to the visible position
		unselected.setLocation(0,0);
		selected.setLocation(0,55);
	}
}