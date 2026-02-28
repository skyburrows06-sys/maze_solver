package Menus;
import Buttons.ExitButton;
import Buttons.LoadMazeButton;
import Buttons.NewMazeButton;
import Buttons.SaveMazeButton;
import Uncategorised.Cell;
import java.awt.BorderLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class EndMenu extends MenuPannel{

	//declaring the global variables
	public Cell[][] cellArr;
	public int width;
	public int height;
	
	public EndMenu(Cell[][] cellArr, int width, int height)
	{
		/*
		 The purpose of this class is to create an end menu, which is the
		 window that will be brought up after the maze has been solved. It
		 contains buttons that allow the user to save the previously ran
		 maze, load or create a new maze, or exit the application
		 */
		
		this.cellArr = cellArr;
		this.width = width;
		this.height = height;
		
		//this creates the background image to the frame
		JPanel background = new JPanel();
		background.setSize(400,400);
		background.setLayout(new BorderLayout());
		background.add(new JLabel(new ImageIcon("src\\Images\\end_menu.png")),BorderLayout.NORTH);
		
		//this creates the new maze button and the save maze button
		NewMazeButton newMazeButton = new NewMazeButton(49, 103, 52, 202, null, this);
		SaveMazeButton saveMazeButton = new SaveMazeButton(150,174,52,202,this);
		LoadMazeButton loadMazeButton = new LoadMazeButton(49, 245, 52, 202, null, this);
		ExitButton exitButton = new ExitButton(150, 316, 52, 202, this, null);
		
		//this adds the background, as well as the new maze, save maze, load maze and exit buttons
		this.add(newMazeButton);
		this.add(saveMazeButton);
		this.add(loadMazeButton);
		this.add(exitButton);
		this.add(background);		
		
		this.setVisible(true);
	}
}
