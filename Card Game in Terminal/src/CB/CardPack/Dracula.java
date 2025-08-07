package CB.CardPack;
import java.util.Random;
import java.util.Scanner;

import CB.Card;
import CB.GameBoard;
//silver
public class Dracula extends Card{

	
	public Dracula(GameBoard gameBoard) {
		super("Dracula", "DRACL", 3, "The legendary vampire lord, ruler of the night.", " Deploy: Drain the all life of chosen friendly unit (destroy it) and boost\n"
				+ "itself by the same amount.", gameBoard);
		this.setType("Silver");
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public void deploy(boolean isPlayer) {
		// TODO Auto-generated method stub
		if(isPlayer && gameBoard.getAllAlliedCards().size() != 0) {
			Scanner scan = new Scanner(System.in);
			
			System.out.println("Enter index of a friendly card to destroy");
			String in = scan.next();
			

				int col = -1;
				switch(in.charAt(1)) {
				case 'Q':
					col = 0;
					break;
				case 'W':
					col = 1;
					break;
				case 'E':
					col = 2;
					break;
				case 'R':
					col = 3;
					break;
				default:
					break;
				}
				
				int row = Character.getNumericValue(in.charAt(0))-1;
				
				//checkforvalidity
	        	if(col == -1 || ( row != 2 && row != 3)) {
					System.out.println("INVALID INPUT.");
				}else {
					int boostamount = gameBoard.gameBoardCards[row][col].getPower();
					this.boost(boostamount);
					gameBoard.gameBoardCards[row][col] = null;
					
					
				}
	        	
			
		}else if(!isPlayer  && gameBoard.getAllEnemyCards().size()!=0) {
			Random rn = new Random();
			int rand = rn.nextInt(gameBoard.getAllEnemyCards().size());
			this.boost(gameBoard.getAllEnemyCards().get(rand).getPower());
			gameBoard.getAllEnemyCards().get(rand).equals(null);
		}
		
		
	}

	@Override
	public void additionalP(boolean isPlayer) {
		// TODO Auto-generated method stub
		
	}
	
	

}
