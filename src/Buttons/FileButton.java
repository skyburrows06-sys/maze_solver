package Buttons;
import Menus.LoadMazeMenu;
import Menus.SaveMazeMenu;
import Menus.StartMenu;
import Uncategorised.MazeBuild;
import java.awt.BorderLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class FileButton extends JPanel implements MouseListener{
	
	//declaring global variables
	int fileNum;
	boolean mode;
	File file;
	SaveMazeMenu sm;
	LoadMazeMenu lm;
	JLabel img;
	JLabel push;
	
	public FileButton(int fileNum, boolean mode, File file, SaveMazeMenu sm, LoadMazeMenu lm, String image)
	{
		/*
		 This class acts as a button that when pressed, can either load a
		 maze from the files stored locally, or store a maze in those files.
		 */
		
		//this class contains the logic for the buttons that load / save mazes
		
		this.fileNum = fileNum;
		this.mode = mode;
		this.file = file;
		this.lm = lm;
		this.sm = sm;
		
		//this creates the numbering on the buttons
		this.setLayout(new BorderLayout());
		img = new JLabel(new ImageIcon("src\\Images\\"+image));
		
		//this adds the numbering on the buttons
		this.add(img, BorderLayout.NORTH);
		
		this.addMouseListener(this);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		//the mode determines whether the object will be saving or loading a maze
		if(mode == true)
		{
			int width;
			int height;
			
			/*to summarise, the below code reads the saved file and creates a 2D array which stores the colours of the cells.
			This will later be used to determine the cell's properties*/
			try {
	            File Obj = new File(fileNum+".txt");
	            Scanner Reader = new Scanner(Obj);
	            
	            //this saves teh height and width of the maze
	            width = Integer.valueOf(Reader.nextLine());
	            height = Integer.valueOf(Reader.nextLine());
	            
	            //this reads through the file and stores the colour of the cells in the 2D array colourArr
	            char colourArr[][] = new char[width][height];
	            for(int i = 0; i < height; i++)
	            {
	            	for (int j = 0; j < width; j++)
	            	{
						colourArr[j][i] = Reader.nextLine().toCharArray()[0];
	            	}
	            }
	            
	            //this disposes of the load menu and creates a new maze with the coditions read from the file
	            lm.dispose();
	            new MazeBuild(width, height, fileNum, colourArr);
	            
	            Reader.close();
	        }
	        catch (FileNotFoundException e1) {
	            System.out.println("An error has occurred.");
	            e1.printStackTrace();
	        }
		}
		else
		{
			//this gets rid of the old save and creates a new save with the same name as the deleted save
			file.delete();
			File Obj = new File(fileNum+".txt");
			try {
	            Obj.createNewFile();
	        }
			catch (IOException e1) {
	            e1.printStackTrace();
	        }
			
			//this stores teh height and width line by line, followed by the cell's colour. this will later be used to reconstruct the cell array
			try {
	            FileWriter Writer
	                = new FileWriter(fileNum+".txt");
	            Writer.write(sm.width+"\n");
	            Writer.write(sm.height+"\n");
	            for(int i = 0; i < sm.height; i++)
	            {
	            	for(int j = 0; j < sm.width; j++)
	            	{
	            		Writer.write(sm.cellArr[j][i].colChar+"\n");
	            	}
	            }
	            Writer.close();
	        }
	        catch (IOException e1) {
	            e1.printStackTrace();
	        }
			
			//this disposes of the save menu and creates a new start menu
			new StartMenu();
			sm.dispose();
		}
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
}
