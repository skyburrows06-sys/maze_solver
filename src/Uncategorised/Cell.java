package Uncategorised;
import java.awt.Color;
import javax.swing.JPanel;

public class Cell extends JPanel{
	
	//initialising the global variables
	Color colour = Color.WHITE;
	public char colChar = 'w';
	boolean isEnd = false;
	int x;
	int y;
	int cost = 1000;
	int costHome = 0;

	Cell previousCell;
	boolean isPath = true;
	
	Cell(int posX,int posY)
	{
		/*
		 The purpose of this class is to create a panel that can be added to a window,
		 and will display one block colour. It can represent a path, wall, start or
		 end panel in the maze. It stores values which are essential in calculating
		 the optimal route through the maze that the user will define.
		 */
		
		this.setBounds(posX, posY, 10, 10);
		this.setBackground(colour);
		this.isPath = false;
	}
	
	public void Colour(char colour)
	{
		/*this sets the colour of the cell. The respective colours will give the cell unique properties. 'w' is wall. 'b' is
		path. 'y' is solved path. 'r' is the end. 'g' is the start.*/
		if(this.colour != Color.RED && this.colour != Color.GREEN)
		{
			switch (colour)
			{
				case 'w':
					this.setBackground(Color.WHITE);
					this.colour = Color.WHITE;
					this.colChar = 'w';
					isPath = false;
					break;
				case 'b':
					this.setBackground(Color.BLACK);
					this.colour = Color.BLACK;
					this.colChar = 'b';
					isPath = true;
					break;
				case 'y':
					this.setBackground(Color.YELLOW);
					this.colour = Color.YELLOW;
					this.colChar = 'b';
					break;
				case 'r':
					this.setBackground(Color.RED);
					this.colour = Color.RED;
					this.colChar = 'r';
					isPath = true;
					isEnd = true; 
					break;
				case 'g':
					this.setBackground(Color.GREEN);
					this.colour = Color.GREEN;
					this.colChar = 'g';
					isPath = true;
					break;
			}
		}
	}
	public void Select(char colour)
	{
		//this sets the background to the character corresponding to what was parsed into the method.
		switch (colour)
		{
		case 'w':
			this.setBackground(Color.WHITE);
			break;
		case 'b':
			this.setBackground(Color.BLACK);
			break;
		case 'r':
			this.setBackground(Color.RED);
			break;
		case 'g':
			this.setBackground(Color.GREEN);
			break;
		case 'y':
			this.setBackground(Color.YELLOW);
			break;
		}
	}
	public void Deselect()
	{
		//this sets the background to the real colour of the cell, indicating that it is no longer selected.
		this.setBackground(colour);
	}
}
