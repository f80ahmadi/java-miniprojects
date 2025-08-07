package CB.CardPack;
import java.util.Random;
import java.util.Scanner;

import CB.Card;
import CB.GameBoard;
//silver
public class Legolas extends Card{



	public Legolas(GameBoard gameBoard) {
		super("Legolas Greenleaf", "LEGOL", 3, " The Prince of the Woodland Realm and a master archer.", "Deploy: Damage chosen enemy unit by 3.", gameBoard);
		// TODO Auto-generated constructor stub
		this.setType("Silver");
	}

	@Override
	public void deploy(boolean isPlayer) {
		if(isPlayer && gameBoard.getAllEnemyCards().size() != 0) {
			Scanner scan = new Scanner(System.in);
			
			System.out.println("Enter index of an enemy card to damage");
			String enemyin = scan.next();
			

				int col = -1;
				switch(enemyin.charAt(1)) {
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
				
				int row = Character.getNumericValue(enemyin.charAt(0))-1;
				
				//checkforvalidity
	        	if(col == -1 || ( row != 0 && row != 1)) {
					System.out.println("INVALID INPUT.");
				}else {
					gameBoard.gameBoardCards[row][col].damage(3);
					
					
				}
	        	
			
		}else if(!isPlayer  && gameBoard.getAllAlliedCards().size()!=0) {
			Random rn = new Random();
			int rand = rn.nextInt(gameBoard.getAllAlliedCards().size());
			gameBoard.getAllAlliedCards().get(rand).damage(3);

		}
		
	}

	@Override
	public void additionalP(boolean isPlayer) {
		// TODO Auto-generated method stub
		
	}

}
