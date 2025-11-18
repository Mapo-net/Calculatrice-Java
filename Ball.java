import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JPanel;


public class Ball extends JPanel{
	private int posX = 0 ;
	private int posY = 0 ;
	
	public void paintComponent(Graphics g){
		
		g.setColor(Color.black);
		g.fillRect(0,0,this.getWidth(),this.getHeight());
		
		g.setColor(Color.red);
		g.fillOval(posX, posY, this.getWidth()/15,this.getWidth()/15);
	}
	
	public void setPosX(int posX) {
		this.posX = posX;
		}
	public void setPosY(int posY) {
		this.posY = posY;
		}
	public int getPosX() {
		return this.posX;
		}
	public int getPosY() {
		return this.posY;
		}
}