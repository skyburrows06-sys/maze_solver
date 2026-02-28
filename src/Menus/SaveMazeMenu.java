package Menus;
import Buttons.BackButton;
import Buttons.FileButton;
import Uncategorised.Cell;
import java.awt.BorderLayout;
import java.awt.Color;
import java.io.File;
import java.io.IOException;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class SaveMazeMenu extends MenuPannel{

	public int width;
	public int height;
	public Cell[][] cellArr;
	public EndMenu endMenu;
	
	public SaveMazeMenu(Cell[][] cellArr, int width, int height, EndMenu endMenu)
	{
		/*
		 This class contains the buttons for all the files that the user
		 can access to save the loaded maze.
		 */
		
		this.endMenu = endMenu;
		this.width = width;
		this.height = height;
		this.cellArr = cellArr;
		
		//creates new 1 - 5 files if they do not already exist
		File Obj1 = new File("1.txt");
		try {
            Obj1.createNewFile();
        }
		catch (IOException e) {
            e.printStackTrace();
        }
		
		File Obj2 = new File("2.txt");
		try {
            Obj2.createNewFile();
        }
		catch (IOException e) {
            e.printStackTrace();
        }
		
		File Obj3 = new File("3.txt");
		try {
            Obj3.createNewFile();
        }
		catch (IOException e) {
            e.printStackTrace();
        }
		
		File Obj4 = new File("4.txt");
		try {
            Obj4.createNewFile();
        }
		catch (IOException e) {
            e.printStackTrace();
        }
		
		File Obj5 = new File("5.txt");
		try {
            Obj5.createNewFile();
        }
		catch (IOException e) {
            e.printStackTrace();
        }
		
		//creates the class background
		JPanel background = new JPanel();
		background.setSize(400,400);
		background.setLayout(new BorderLayout());
		background.add(new JLabel(new ImageIcon("src\\Images\\file_menu.png")),BorderLayout.NORTH);
		
		//creates the 1 - 5 save buttons for the class, allowing the user to click the mand save the maze to that file
		FileButton one = new FileButton(1,false, Obj1, this, null, "1.png");
		one.setBounds(70,101,32,38);
		one.setBackground(Color.BLACK);
		
		FileButton two = new FileButton(2,false, Obj2, this, null, "2.png");
		two.setBounds(70,154,32,38);
		two.setBackground(Color.BLACK);
		
		FileButton three = new FileButton(3,false, Obj3,this, null, "3.png");
		three.setBounds(70,205,32,38);
		three.setBackground(Color.BLACK);
		
		FileButton four = new FileButton(4,false, Obj4, this, null, "4.png");
		four.setBounds(70,257,32,38);
		four.setBackground(Color.BLACK);
		
		FileButton five = new FileButton(5,false, Obj5, this, null, "5.png");
		five.setBounds(70,309,32,38);
		five.setBackground(Color.BLACK);
		
		BackButton back = new BackButton(320, 350, 25, 60, null, this, null);
		
		//adds the background and the buttons
		this.add(back);
		this.add(five);
		this.add(four);
		this.add(three);
		this.add(two);
		this.add(one);
		this.add(background);
		
		this.setVisible(true);
	}
}
