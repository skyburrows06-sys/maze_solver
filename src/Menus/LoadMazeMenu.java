package Menus;
import Buttons.BackButton;
import Buttons.FileButton;
import java.awt.BorderLayout;
import java.awt.Color;
import java.io.File;
import java.io.IOException;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class LoadMazeMenu extends MenuPannel{

	public LoadMazeMenu()
	{		
		/*
		 This class contains the buttons for all the files that the user 
		 can access to load a saved maze
		 */
		
		//this attempst to create the 5 save files if they do not already exists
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
		
		BackButton back = new BackButton(320, 350, 25, 60, this, null, null);
		
		//this creates the background image for the panel
		JPanel background = new JPanel();
		background.setSize(400,400);
		background.setLayout(new BorderLayout());
		background.add(new JLabel(new ImageIcon("src\\Images\\file_menu.png")),BorderLayout.NORTH);
		
		//this creates the buttons which access the files to be loaded
		FileButton one = new FileButton(1,true, Obj1, null, this, "1.png");
		one.setBounds(70,101,32,38);
		one.setBackground(Color.BLACK);
		if(Obj1.length() == 0)
		{
			one.setVisible(false);
		}
		
		FileButton two = new FileButton(2,true, Obj2, null, this, "2.png");
		two.setBounds(70,154,32,38);
		two.setBackground(Color.BLACK);
		if(Obj2.length() == 0)
		{
			two.setVisible(false);
		}
		
		FileButton three = new FileButton(3,true, Obj3, null, this, "3.png");
		three.setBounds(70,205,32,38);
		three.setBackground(Color.BLACK);
		if(Obj3.length() == 0)
		{
			three.setVisible(false);
		}
		
		FileButton four = new FileButton(4,true, Obj4, null, this, "4.png");
		four.setBounds(70,257,32,38);
		four.setBackground(Color.BLACK);
		if(Obj4.length() == 0)
		{
			four.setVisible(false);
		}
		
		FileButton five = new FileButton(5,true, Obj5, null, this, "5.png");
		five.setBounds(70,309,32,38);
		five.setBackground(Color.BLACK);
		if(Obj5.length() == 0)
		{
			five.setVisible(false);
		}
		
		//this adds the buttons and the background image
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
