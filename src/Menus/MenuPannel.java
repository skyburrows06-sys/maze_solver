package Menus;
import javax.swing.JFrame;

public class MenuPannel extends JFrame{

	protected MenuPannel() //The access modifier is protected as this format should only be available in this package
	{
		/*
		 This class acts as the template for all other window classes,
		 it defines the standard size, layout and default close operation,
		 as well as ensuring that none of teh windows that are created
		 using this class cannot be resized.
		 */
		
		//sets key properties for the class
		this.setSize(414,437);
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setLayout(null);
		this.setResizable(false);
	}
}
