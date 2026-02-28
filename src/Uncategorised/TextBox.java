package Uncategorised;
import Menus.NewMazeMenu;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class TextBox extends JPanel implements MouseListener
{
	public boolean selected = false;
	public String content = "";
	NewMazeMenu m;
	JLabel label = new JLabel();
	
	public TextBox(NewMazeMenu m)
	{
		/*
		 The purpose of this class is to to create a text box in the form of a JPanel
		 that the user can type only numbers in to, which can be added to any window
		 */
		
		this.m = m;
		
		this.setBackground(new Color(255,255,255,255));
		this.addMouseListener(this);
			
		//creates a label for the pannel
		label.setBounds(5,2,this.getX()-10, this.getY()-5);
		label.setFont(new Font("Serif", Font. BOLD, 28));
		
		this.add(label);
	}
	public void RemoveLastChar()
	{
		//removes the last saved character of the string "content"
		char[] contentArr = content.toCharArray();
		content = "";
		for (int i = 0; i < contentArr.length - 1; i++)
		{
			content += contentArr[i];
		}
		label.setText(content);
	}
	public void AddKey(char c)
	{
		//adds the switched character to the String "content"
		content += c;
		label.setText(content);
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
		//selects the text box
		m.DisableTextBoxes();
		this.setBackground(new Color(200,200,200,255));
		selected = true;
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
