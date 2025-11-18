import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;

import javax.swing.JLabel;
import java.awt.Color;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;


//fenêtre qui assemble tous les layouts
public class exerciceCalculatrice extends JFrame implements MouseListener{
	private Operation op = new Operation();
	private Ball ball = new Ball();
	
	private GridBagLayout gbl = new GridBagLayout();
	private GridBagConstraints gblc = new GridBagConstraints();
	private GridBagLayout gblAffichage = new GridBagLayout();
	private GridBagConstraints gblcAffichage = new GridBagConstraints();
	
	private JPanel pan = new JPanel(gbl);
	private JPanel panAffichage = new JPanel(gblAffichage);
	
	private JLabel Affichage = new JLabel();
    private JLabel Calcul = new JLabel();
    private JLabel Log = new JLabel();
    
    
    public void Jwindow(){
        
        this.setTitle("Calculatrice");
        this.setSize(400, 500);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);             
        this.setResizable(true);
        this.setAlwaysOnTop(true);
        
        this.addMouseListener(this);
        
        //text qui servira a afficher
        Affichage.setFont(Affichage.getFont().deriveFont(50f));
        Affichage.setBackground(Color.black);
        Affichage.setForeground(Color.green);

        Calcul.setFont(Calcul.getFont().deriveFont(30f));
        Calcul.setBackground(Color.black);
        Calcul.setForeground(Color.green);
        
        Log.setFont(Log.getFont().deriveFont(20f));
        Log.setBackground(Color.black);
        Log.setForeground(Color.green);
        
        pan.setBackground(Color.black);
        panAffichage.setBackground(Color.black);
        this.setContentPane(pan);
        
        //agencement de l'affichage
        gblcAffichage.gridx = 0;
        gblcAffichage.gridwidth = 4;
        gblcAffichage.gridy = 0;
        gblcAffichage.gridheight = 2;
        gblcAffichage.weightx = 1f;
        gblcAffichage.weighty = 1f;
        gblcAffichage.fill = GridBagConstraints.BOTH;
        panAffichage.add(Affichage, gblcAffichage);
        
        gblcAffichage.gridx = 5;
        gblcAffichage.gridwidth = 1;
        gblcAffichage.gridy = 0;
        gblcAffichage.gridheight = 1;
        gblcAffichage.weightx = 0.3f;
        gblcAffichage.weighty = 0.3f;
        gblcAffichage.gridwidth = GridBagConstraints.REMAINDER;
        panAffichage.add(Calcul, gblcAffichage);
        
        gblcAffichage.gridx = 5;
        gblcAffichage.gridwidth = 1;
        gblcAffichage.gridy = 1;
        gblcAffichage.gridheight = 1;
        gblcAffichage.gridwidth = GridBagConstraints.REMAINDER;
        panAffichage.add(Log, gblcAffichage);
        
        
        
        //agencement de la fenêtre global
        gblc.gridx = 0;
        gblc.gridwidth = 4;
        gblc.gridy = 0;
        gblc.gridheight = 1;
        gblc.weightx = 0.5f;
		gblc.weighty = 0.5f;
		gblc.fill = GridBagConstraints.BOTH;
		gblc.gridwidth = GridBagConstraints.REMAINDER;
        this.getContentPane().add(panAffichage, gblc);
        
        gblc.gridx = 0;
        gblc.gridy = 1;
        gblc.weightx = 1.0f;
		gblc.weighty = 1.0f;
        this.getContentPane().add(ball, gblc);
     
        gblc.gridx = 0;
        gblc.gridwidth = 4;
        gblc.gridy = 2;
        gblc.gridheight = 5;
        this.getContentPane().add(op.grid(), gblc);
        
        this.setVisible(true);
        go(); 
        System.out.println("fait");
        }
    //fonction qui anime la balle
    public void go() {
    	
    	boolean action = true;
    	int dirX = 1;
    	int dirY = 1;

    	
    	while(action == true){
    		
    		//garde la balle dans la frame 
    		if (dirX == 1 && ball.getPosX() >= ball.getWidth() - ball.getWidth()/15){
    			dirX = -1;
    		}else if(dirX == -1 && ball.getPosX() <= 0){dirX = 1;}
    		if (dirY == 1 && ball.getPosY() >= ball.getHeight() - ball.getWidth()/15){
    			dirY = -1;
    		}else if(dirY == -1 && ball.getPosY() <= 0){dirY = 1;}
    		
    		ball.setPosX(ball.getPosX() + dirX);
    		ball.setPosY(ball.getPosY() + dirY);
    		ball.repaint();
    		
    		//delai le temps de l'action
    		try {
    		      Thread.sleep(5);
    		    } catch (InterruptedException e) {
    		      e.printStackTrace();
    		    }
    	}
    }
    
    //fonction pour reset l'affichage
    public void mouseClicked(MouseEvent event) { }

    public void mouseEntered(MouseEvent event) { }

    public void mouseExited(MouseEvent event) { }

    public void mousePressed(MouseEvent event) { }

    public void mouseReleased( MouseEvent event ) {
    	Affichage.setText(Float.toString(op.getAdd()));
    	Calcul.setText(op.getOperation());
    	Log.setText(Float.toString(op.getResult()));
    }
    
    public static void main(String[] args){
        exerciceCalculatrice window = new exerciceCalculatrice();
        window.Jwindow();

    } 
}