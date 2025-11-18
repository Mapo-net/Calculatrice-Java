import javax.swing.JPanel;
import javax.swing.JButton;

import java.awt.Color;
import java.awt.Font;
import java.awt.Container;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; 



public class Operation extends JPanel implements ActionListener{ 
	
	//initialisation des layout et des boutons
	private GridBagLayout gbl = new GridBagLayout();
	private GridBagConstraints gblc = new GridBagConstraints(); 
	private JPanel panel = new JPanel(gbl);
	
	private float result ;
	private float add ;
	private String operation ;
	private String addInput;
	private String[][] symbole = {
			{"X","/","%","Clear"},
			{"7","8","9","+"},
			{"4","5","6","-"},
			{"1","2","3","="},
			{"0","00",".","="}};
	
	//layout de boutons
	public Container grid(){
    	
    	panel.setBackground(Color.black);
    	
    	//création des boutons 
    	for(int rows = 0;rows < symbole.length;rows++) {
    		for(int columns = 0;columns < symbole[rows].length;columns++) {
        		JButton button = new JButton(symbole[rows][columns]);
        		button.setFont(button.getFont().deriveFont(Font.BOLD, 20f));
        		button.setBackground(Color.black);;
        		button.setForeground(Color.green);
        		
        		gblc.gridx = columns;
        		gblc.gridy = rows;
        		gblc.weightx = 1.0f;
        		gblc.weighty = 1.0f;
        		gblc.fill = GridBagConstraints.BOTH;
        		
        		//ne crée pas de bouton 
        		if(symbole[rows][columns] == symbole[rows][negativeIndex(columns,-1,4)] 
        			&& symbole[rows][negativeIndex(columns,-1,4)] != symbole[rows][negativeIndex(columns,-2,4)] 
        			||symbole[rows][columns] == symbole[negativeIndex(rows,-1,4)][columns] 
        			&& symbole[negativeIndex(rows,-1,4)][columns] == symbole[negativeIndex(rows,-2,4)][columns] ){
        		        
        		//crée un bouton avec une taille qui varie en fonction de l'agencencement dans la variable symbole
        		}else{
        			gblc.gridheight = 1;
    				gblc.gridwidth = 1;
        			if(rows < symbole.length - 1 && symbole[rows][columns] != symbole[negativeIndex(rows,-1,4)][columns]){
	        			if(symbole[rows][columns] == symbole[rows+1][columns] ){
	        				gblc.gridheight = 2;
	        				gblc.gridwidth = 1;
	        			}
	        		
	        		}else if(columns < symbole[rows].length - 1 && symbole[rows][columns] != symbole[rows][negativeIndex(columns,-1,4)]){
	        			if(symbole[rows][columns] == symbole[rows][columns+1] ){
	        				gblc.gridheight = 1;
	        				gblc.gridwidth = 2;
	        			}
	        			
	        		}
        			if(columns == symbole[rows].length - 1) {
        				gblc.gridwidth = GridBagConstraints.REMAINDER;
        			}
        			panel.add(button, gblc);
        			button.addActionListener(this);
        		}
    		}
    	}
    	
    	return panel;
	}
	
	//fonction qui execute l'action des boutons
	public void actionPerformed(ActionEvent args) {
		String input = args.getActionCommand();
		
		if(input == "X"||input == "/"||input == "%"||input == "+"||input == "-") {
			operation = input;
			if(add != 0 && result == 0) {
				result = add;
				add = 0;
				addInput = "";
			}
			
		}else if(input == "Clear") {
			operation = "";
			add = 0;
			addInput = null;
			result = 0;
			
		}else if(input == "=") {
			
			if(result != 0 && operation != "") {
				if(operation == "+") {
					add = result + add;
				}else if(operation == "-") {
					add = result - add;
				}else if(operation == "/") {
					add = result / add;
				}else if(operation == "X") {
					add = result * add;
				}else if(operation == "%") {
					add = result % add;
				}
				operation = "";
				addInput = null;
				result = 0;
				
			}			
		}else if(input == "1"||input == "2"||input == "3"||input == "4"||input == "5"||input == "6"
				||input == "7"||input == "8"||input == "9"||input == "0"||input == "00"||input == ".") {

			if(addInput == null && input == "."){addInput = "0.";System.out.println("fait");System.out.println(addInput);}
			else if(add == 0.0 && input != "." && addInput != "0."){addInput = input;System.out.println("fait");}
			else{addInput += input;}
			
			add = Float.parseFloat(addInput);
		}
	}
	
	//fonction get pour l'affichage
	public float getResult() {
		return this.result;
		}
	public float getAdd() {
		return this.add;
		}
	public String getOperation() {
		return this.operation;
		}
	

    //fonction pour utiliser un index négatif dans une liste
	static int negativeIndex(int indexNow,int indexNeg,int arraySize){
		int indexRes = indexNow + indexNeg;
		if(indexRes >= 0 ) {
			return indexRes;
		}else {
			while(indexRes <= 0) {
				indexRes += arraySize;
			}
			return indexRes;
		} 
	}
}
