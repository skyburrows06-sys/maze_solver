package Uncategorised;
import Menus.EndMenu;
import Menus.MenuPannel;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Stack;
import javax.swing.JLabel;

public class MazeBuild extends MenuPannel implements KeyListener
{
	//established global variables
	static Cell[][] cellArr;
	static int posX;
	static int posY;
	static char colour = 'g';
	static char direction;
	static int colourIndicator = 0;
	static int phase = 0;
	static Cell start = null;
	static Cell end = null;
	static int width;
	static int height;
	static Stack<Cell> junctionStack = new Stack<>();
	static boolean endFound;
	static JLabel placeStart;
	static JLabel placeEnd;
	static JLabel solve;
	static JLabel moveOn;
	static JLabel endNotFound;
	static JLabel switchLbl1;
	static JLabel switchLbl2;
	static char[][] colourArr;
	
	public MazeBuild(int width, int height, int fileNum, char[][] colourArr)
	{
		/*
		 This is the most important class in my software. It contains all the methods
		 that can locate the shortest path to the end in an efficient manor.
		 
		 First, a window is created that contains a grid of panels of x width and y
		 height, as determined by the user when they defined the dimensions of the maze,
		 or the file that the maze was loaded from. The user then gets prompted to place
		 the start and end tiles for the maze.
		 
		 Next, the user gets to define their path, signified by the black panels. They
		 are told that they can press 'E' to switch between wall and tile placing modes.
		 
		 Finally they are prompted to press 'Entr' to solve the maze. The maze will then
		 calculate if a route is possible. If so, the A* algorithm will then be applied
		 to find the shortest path to the end. This path will be displayed in yellow. If
		 not, no math will appear.
		 
		 the user is then told to press 'Entr' to exit the solution window, at their leisure
		 */
		
		//this stes all variables to what has been specified by the creator
		this.height = height;
		this.width = width;
		this.setSize(24+12*width+10,12*height+100);
		this.addKeyListener(this);
		this.colourArr = colourArr;
		posX = 0;
		posY = 0;
		endFound = false;
		phase = 0;
		colour = 'g';
		
		//this initiates the array of cells for the maze
		cellArr = new Cell[width][height];
		
		//this initiates a teh set of instructions at the bottom of the maze pannel
		placeStart = new JLabel();
		placeStart.setBounds(0,12*height-30,100, 100);
		placeStart.setFont(new Font("Serif", Font. BOLD, 13));
		placeStart.setText("Place the start tile");
		
		endNotFound = new JLabel();
		endNotFound.setBounds(0,12*height-15,100, 100);
		endNotFound.setFont(new Font("Serif", Font. BOLD, 13));
		endNotFound.setText("End not found");
		endNotFound.setForeground(Color.RED);
		endNotFound.setVisible(false);
		
		switchLbl1 = new JLabel();
		switchLbl1.setBounds(0,12*height-15,100, 100);
		switchLbl1.setFont(new Font("Serif", Font. BOLD, 13));
		switchLbl1.setText("Press E to switch");
		switchLbl1.setForeground(Color.BLUE);
		switchLbl1.setVisible(false);
		
		switchLbl2 = new JLabel();
		switchLbl2.setBounds(0,12*height-5,100, 100);
		switchLbl2.setFont(new Font("Serif", Font. BOLD, 13));
		switchLbl2.setText("path and wall");
		switchLbl2.setForeground(Color.BLUE);
		switchLbl2.setVisible(false);
		
		placeEnd = new JLabel();
		placeEnd.setBounds(0,12*height-30,100, 100);
		placeEnd.setFont(new Font("Serif", Font. BOLD, 13));
		placeEnd.setText("Place the end tile");
		placeEnd.setVisible(false);
		
		solve = new JLabel();
		solve.setBounds(0,12*height-30,100, 100);
		solve.setFont(new Font("Serif", Font. BOLD, 13));
		solve.setText("Press entr to solve");
		solve.setVisible(false);
		
		moveOn = new JLabel();
		moveOn.setBounds(0,12*height-30,100, 100);
		moveOn.setFont(new Font("Serif", Font. BOLD, 13));
		moveOn.setText("Press entr to exit");
		moveOn.setVisible(false);
		
		//this adds the set of instructions at the bottom of the maze pannel
		this.add(placeStart);
		this.add(placeEnd);
		this.add(solve);
		this.add(moveOn);
		this.add(switchLbl1);
		this.add(switchLbl2);
		this.add(endNotFound);

		
		//checks if the maze is being loaded from a file or not
		if(fileNum == 0)
		{
			//this creates new cells for the cell array
			for (int i = 0; i < width; i++)
			{
				for (int j = 0; j < height; j++)
				{
					cellArr[i][j] = new Cell((i*12 + 10), (j*12 + 10));
					cellArr[i][j].x = i;
					cellArr[i][j].y = j;
					this.add(cellArr[i][j]);
				}
			}
			cellArr[posX][posY].Select(colour);
			placeStart.setVisible(true);
		}
		else
		{
			//loads new cells based off what has been parsed into this object. It also resets several key properties such as the phase
			for(int i = 0; i < height; i++)
			{
				for(int j = 0; j < width; j++)
				{
					cellArr[j][i] = new Cell((j*12 + 10), (i*12 + 10));
					cellArr[j][i].Colour(colourArr[j][i]);
					cellArr[j][i].x = j;
					cellArr[j][i].y = i;
					if(cellArr[j][i].colour == Color.GREEN)
					{
						start = cellArr[j][i];
					}
					this.add(cellArr[j][i]);
				}
			}
			phase = 2;
			placeStart.setVisible(false);
			switchLbl1.setVisible(true);
			switchLbl2.setVisible(true);
			solve.setVisible(true);
			colour = 'b';
		}
		
		this.setVisible(true);

	}
	static void Update()
	{
		//this updates which cell is selected for placement of path
		cellArr[posX][posY].Deselect();
		switch (direction)
		{
		case 'l':
			if(posX > 0)
			{
				posX--;
			}
			break;
		case 'r':
			if(posX < width-1)
			{
				posX++;
			}
			break;
		case 'u':
			if(posY > 0)
			{
				posY--;
			}
			break;
		case 'd':
			if(posY < height-1)
			{
				posY++;
			}
			break;
		}
		direction = 'n';
		cellArr[posX][posY].Select(colour);
	}
	
	static boolean FindEnd(int x, int y)
	{		
		
		int exits = 0;
		boolean right = false;
		boolean down = false;
		boolean left = false;
		boolean up = false;
		
		if(x+1 != width) //check if cell is at the right edge
		{
			//check is right cell is the end
			if(cellArr[x+1][y].colour == Color.RED)
			{
				cellArr[x][y].Colour('y');
				end = cellArr[x+1][y];
				return true;
			}
			
			//check if right cell is a path
			if(cellArr[x+1][y].colour == Color.BLACK)
			{
				right = true;
				exits++;
			}
		}
		
		if(y+1 != height) //check if cell is at the bottom edge
		{
			//check is below cell is the end
			if(cellArr[x][y+1].colour == Color.RED)
			{
				cellArr[x][y].Colour('y');
				end = cellArr[x][y+1];
				return true;
			}
			
			//check if below cell is a path
			if(cellArr[x][y+1].colour == Color.BLACK)
			{
				down = true;
				exits++;
			}
		}
		
		if(x != 0) //check if cell is at the left edge
		{
			//check is left cell is the end
			if(cellArr[x-1][y].colour == Color.RED)
			{
				cellArr[x][y].Colour('y');
				end = cellArr[x-1][y];
				return true;
			}
			
			//check if left cell is a path
			if(cellArr[x-1][y].colour == Color.BLACK)
			{
				left = true;
				exits++;
			}
		}
		
		if(y != 0) //check if cell is at the top edge
		{
			//check is top cell is the end
			if(cellArr[x][y-1].colour == Color.RED)
			{
				cellArr[x][y].Colour('y');
				end = cellArr[x][y-1];
				return true;
			}
			
			//check if top cell is a path
			if(cellArr[x][y-1].colour == Color.BLACK)
			{
				up = true;
				exits++;
			}
		}
		
		//if there is more than one path, add this cell to the junction list
		if(exits > 1)
		{
			junctionStack.push(cellArr[x][y]);
		}
		
		/*try {
			Thread.sleep(5);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
		cellArr[x][y].Colour('y');
		
		//traverse rest of maze
		if(right)
		{
			return(FindEnd(x+1,y));
		}
		if(down)
		{
			return(FindEnd(x,y+1));
		}
		if(left)
		{
			return(FindEnd(x-1,y));
		}
		if(up)
		{
			return(FindEnd(x,y-1));
		}
		
		//pops last element of the junction stack, and traverses maze from that point
		if(!junctionStack.isEmpty())
		{
			Cell temp = junctionStack.pop();
			return FindEnd(temp.x, temp.y);
		}
		return false;
	}
	
	static void AStarSearch(Cell cell)
	{		
		//checks if surrounding cells are path, and if so calculates the cost of them according to
		//this cell. if it is more efficient it sets the new cost
		if(cell.x+1 != width)
		{
			if(cellArr[cell.x+1][cell.y].isPath == true)
			{
				Check(cellArr[cell.x+1][cell.y], cell);
			}
		}
		if(cell.y+1 != height)
		{
			if(cellArr[cell.x][cell.y+1].isPath == true)
			{
				Check(cellArr[cell.x][cell.y+1], cell);
			}
		}
		if(cell.x != 0)
		{
			if(cellArr[cell.x-1][cell.y].isPath == true)
			{
				Check(cellArr[cell.x-1][cell.y], cell);
			}
		}
		if(cell.y != 0)
		{
			if(cellArr[cell.x][cell.y-1].isPath == true)
			{
				Check(cellArr[cell.x][cell.y-1], cell);
			}
		}
		
		//removes this cell as a path
		cell.isPath = false;
		
		//creates an example cell
		Cell cheapest = new Cell(0,0);
		cheapest.cost = 900;
		
		//checks for lowest cell cost
		for (int i = 0; i < width; i++)
		{ 
			for (int j = 0; j < height; j++)
			{
				if(cellArr[i][j].cost < cheapest.cost && cellArr[i][j].isPath)
				{
					cheapest = cellArr[i][j];
				}
			}
		}
		
		//if the end has not been found, runs teh A star search again defined by the cheapest cell
		if(!endFound)
		{
			AStarSearch(cheapest);
		}
		
		return;
	}
	
	static void Check(Cell cell, Cell prev)
	{
		//checks if the cell is the end
		if(cell == end)
		{
			endFound = true;
			cell.previousCell = prev;
			FindHome(cell);
		}
		else
		{
			//calculates the new cost of the cell and replaces the old cost if it is lower
			int newCost = FindCost(cell, prev);
			if(newCost <= cell.cost)
			{
				cell.cost = newCost;
				cell.previousCell = prev;
				cell.costHome = prev.costHome++;
			}
		}
	}
	
	static int FindCost(Cell cell, Cell prev)
	{
		/*determines the cost of this cell and returns it by finding the manhattan distance
		(dist X + dist Y) and adding it to the cost home from the previous cell*/
		int distanceF;
		if(cell.x < end.x)
		{
			distanceF = end.x - cell.x;
			if(cell.y < end.y)
			{
				distanceF += (end.y - cell.y);
			}
			else
			{
				distanceF += (cell.y - end.y);
			}
		}
		else
		{
			distanceF = cell.x - end.x;
			if(cell.y < end.y)
			{
				distanceF += (end.y - cell.y);
			}
			else
			{
				distanceF += (cell.y - end.y);
			}
		}
		int dist = distanceF + prev.costHome++;
		return(dist);
	}
	
	static void FindHome(Cell cell)
	{
		//checks if teh cell is the start. if not then it sets this cell to the colour of path. it then runs again defined by it's previous cell.
		if(cell == start)
		{
			return;
		}
		cell.Colour('y');
		FindHome(cell.previousCell);
		return;
	}
	
	static void Solve()
	{
		//checks if the end is a part of the path
		if(FindEnd(start.x,start.y))
		{
			//resets all cells after the initial search for the end
			for (int i = 0; i < width; i++)
			{
				for (int j = 0; j < height; j++)
				{
					if(cellArr[i][j].colour == Color.YELLOW)
					{
						cellArr[i][j].Colour('b');
					}
				}
			}
			
			start.costHome = 0;
			
			//runs the A star search defined by the start cell
			AStarSearch(start);
		}
		else
		{
			endNotFound.setVisible(true);
		}
		//switches the instruction labels in the maze window
		solve.setVisible(false);
		moveOn.setVisible(true);
	}
	
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		if (e.getKeyCode() == KeyEvent.VK_ENTER)
		{
			//checks which phase the class is in
			if(phase == 2)
			{
				//if is is in phase 2, it solves the maze and prompts the user to press enter to move on
				switchLbl1.setVisible(false);
				switchLbl2.setVisible(false);
				phase++;
				Solve();
			}
			else if(phase == 3)
			{
				//disposes of this class and creates a new end menu
				new EndMenu(cellArr, width, height);
				this.dispose();
			}
		}
		else if(e.getKeyChar() == ' ')
		{
			//places a tile
			if(phase == 0){
				cellArr[posX][posY].Colour('g');
				placeStart.setVisible(false);
				placeEnd.setVisible(true);
				phase++;
				this.colour = 'r';
				start = cellArr[posX][posY];
			}
			else if ( phase == 1)
			{
				cellArr[posX][posY].Colour('r');
				placeEnd.setVisible(false);
				solve.setVisible(true);
				switchLbl1.setVisible(true);
				switchLbl2.setVisible(true);
				phase++;
				this.colour = 'b';
			}
			else
			{
				cellArr[posX][posY].Colour(colour);
			}
		}
		if(phase < 3)
		{
			//switches between wall and path tiles in p;acement mode
			if(e.getKeyChar() == 'E' || e.getKeyChar() == 'e')
			{
				colourIndicator++;
				switch(colourIndicator%2)
				{
					case 0:
					{
						colour = 'b';
						break;
					}
					case 1:
					{
						colour = 'w';
						break;
					}
				}
				Update();
			}
			else
			{
				//sets the direction that is being traveled indicated by the ke ypressed
				switch(e.getKeyChar())
				{
					case 'a':
						direction = 'l';
						break;
					case 'A':
						direction = 'l';
						break;
					case 'd':
						direction = 'r';
						break;	
					case 'D':
						direction = 'r';
						break;
					case 'w':
						direction = 'u';
						break;
					case 'W':
						direction = 'u';
						break;
					case 's':
						direction = 'd';
						break;
					case 'S':
						direction = 'd';
						break;
				}
				Update();
			}
		}
	}
	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
}
