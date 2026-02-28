package Menus;
import Buttons.ExitButton;
import Buttons.LoadMazeButton;
import Buttons.NewMazeButton;
import java.awt.BorderLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class StartMenu extends JFrame{

	public StartMenu()
	{
		/*
		 This class acts as the start menu of the software. It contains
		 buttons which, as they are labeled, load a new maze from a save
		 file, allow the user to define their own maze, and exit the
		 application
		 */
		//sets key properties for teh class
		this.setSize(414,437);
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setLayout(null);
		this.setResizable(false);
		
		//creates the backround image
		JPanel background = new JPanel();
		background.setSize(400,400);
		background.setLayout(new BorderLayout());
		background.add(new JLabel(new ImageIcon("src\\Images\\start_menu.png")),BorderLayout.NORTH);
		
		//creates the new maze and load maze buttons
		NewMazeButton newMazeButton = new NewMazeButton(49, 129, 52, 202, this, null);
		LoadMazeButton loadMazeButton = new LoadMazeButton(49, 229, 52, 202, this, null);
		ExitButton exitButton = new ExitButton(49, 328, 52, 202, null, this);
		
		//adds the buttons and the background to the pannel
		this.add(loadMazeButton);
		this.add(newMazeButton);
		this.add(exitButton);
		this.add(background);
		
		this.setVisible(true);
	}
}
