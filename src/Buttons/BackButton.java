package Buttons;
import Menus.EndMenu;
import Menus.LoadMazeMenu;
import Menus.NewMazeMenu;
import Menus.SaveMazeMenu;
import Menus.StartMenu;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BackButton extends JPanel implements MouseListener

{
	//this establised the sprites of the object as global variables
	JLabel unselected = new JLabel(new ImageIcon("src\\Images\\back_button.png"));
	JLabel selected = new JLabel(new ImageIcon("src\\Images\\back_button_selected.png"));
	
	LoadMazeMenu loadMazeMenu;
	SaveMazeMenu saveMazeMenu;
	NewMazeMenu newMazeMenu;
	
	public BackButton(int posX, int posY, int h, int w, LoadMazeMenu loadMazeMenu, SaveMazeMenu saveMazeMenu, NewMazeMenu newMazeMenu)
	{
		//stored tghe loaded menus
		this.loadMazeMenu = loadMazeMenu;
		this.saveMazeMenu = saveMazeMenu;
		this.newMazeMenu = newMazeMenu;
		
		//sets the porperties of the object
		this.setLayout(new BorderLayout());
		this.setBounds(posX, posY, w, h);
		this.setBackground(Color.black);
		this.addMouseListener(this);
		
		//adds the sprites		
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
		//opens a new menu and closes the previous one
		if(loadMazeMenu != null)
		{
			new StartMenu();
			loadMazeMenu.dispose();
			
		}
		else if(saveMazeMenu != null)
		{
			new EndMenu(saveMazeMenu.endMenu.cellArr, saveMazeMenu.endMenu.width, saveMazeMenu.endMenu.height);
			saveMazeMenu.dispose();
		}
		else
		{
			new StartMenu();
			newMazeMenu.dispose();
		}
		
	}
	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		//this disposes of the menu and creates a new load menu screen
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