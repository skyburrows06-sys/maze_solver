package Menus;
import Buttons.BackButton;
import Buttons.FinishButton;
import Uncategorised.MazeBuild;
import Uncategorised.TextBox;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class NewMazeMenu extends MenuPannel implements KeyListener
{
	TextBox widthTextBox;
	TextBox heightTextBox;
	int width;
	int height;
	
	public NewMazeMenu()
	{
		/*
		 This class acts as a window, that contains 2 text boxes, clearly
		 labeled, which the user can use to enter the height and with of
		 the maze they wish to create.
		 */
		
		this.addKeyListener(this);
		this.add(new FinishButton(255, 346, 97, 32, this));
		
		//creates the background image
		JPanel background = new JPanel();
		background.setSize(400,400);
		background.setLayout(new BorderLayout());
		background.add(new JLabel(new ImageIcon("src\\Images\\size_definition_menu.png")),BorderLayout.NORTH);
		
		BackButton back = new BackButton(320, 100, 25, 60, null, null, this);
		
		//creates the width and height text boxes
		widthTextBox = new TextBox(this);
		widthTextBox.setBounds(255,170,100,40);
		widthTextBox.setBackground(new Color(200,200,200,255));
		widthTextBox.selected = true;
		
		heightTextBox = new TextBox(this);
		heightTextBox.setBounds(255,275,100,40);
		
		//adds the text boxes and the background
		this.add(back);
		this.add(widthTextBox);
		this.add(heightTextBox);
		this.add(background);
		
		this.setVisible(true);
	}
	
	public void DisableTextBoxes()
	{
		//disables all text boxes
		widthTextBox.selected = false;
		widthTextBox.setBackground(Color.white);
		heightTextBox.selected = false;
		heightTextBox.setBackground(Color.white);
	}

	@Override
	public void keyTyped(KeyEvent e) {
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		if (widthTextBox.selected)
		{
			//adds text to teh width text box
		    if(e.getKeyCode() == 8)
		    {  
		        widthTextBox.RemoveLastChar();
		    }
		    else if (e.getKeyCode() == 10)
		    {
		    	this.DisableTextBoxes();
		    	heightTextBox.setBackground(new Color(200,200,200,255));
				heightTextBox.selected = true;
		    }
		    else if (CheckIfNum(e.getKeyChar()))
			{
				widthTextBox.AddKey(e.getKeyChar());
			}
		}
		else if (heightTextBox.selected)
		{
			//adds text to the height text box
			if(e.getExtendedKeyCode() == 8)
		    {  
		        heightTextBox.RemoveLastChar();
		    }
			else if (e.getKeyCode() == 10)
		    {
		    	this.DisableTextBoxes();
				widthTextBox.setBackground(new Color(200,200,200,255));
				widthTextBox.selected = true;
		    }
		    else if (CheckIfNum(e.getKeyChar()))
			{
				heightTextBox.AddKey(e.getKeyChar());
			}
		}
	}
	
	public void Finalise()
	{
		//is theere are valid values in both text boxes, creates a new maze build pannel and disposes of the new maze menu
		if(widthTextBox.content != "" && heightTextBox.content != "")
		{
			if (Integer.valueOf(widthTextBox.content) > 2 && Integer.valueOf(widthTextBox.content) < 41 &&
					Integer.valueOf(heightTextBox.content) > 2 && Integer.valueOf(heightTextBox.content) < 41)
			{
				new MazeBuild(Integer.valueOf(widthTextBox.content), Integer.valueOf(heightTextBox.content), 0, null);
				this.dispose();
			}		
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		//if the enter key is pressed the Finalise() method is called
		if(e.getKeyCode() == KeyEvent.VK_ENTER)
		{
			Finalise();
		}
	}
	
	public boolean CheckIfNum(char c)
	{
		//checks if the parsed character is a number
		boolean valid = false;
		switch(c)
		{
		case '0':
			valid = true;
			break;
		case '1':
			valid = true;
			break;
		case '2':
			valid = true;
			break;
		case '3':
			valid = true;
			break;
		case '4':
			valid = true;
			break;
		case '5':
			valid = true;
			break;
		case '6':
			valid = true;
			break;
		case '7':
			valid = true;
			break;
		case '8':
			valid = true;
			break;
		case '9':
			valid = true;
			break;
		}
		return valid;
	}
}
