package CB.CardPack;

import CB.Card;
import CB.GameBoard;

public class Griffin extends Card{



	public Griffin(GameBoard gameBoard) {
		super("Griffin", "GRIFF", 3, " A majestic creature with the body of a lion and the wings of an eagle.", "Deploy: Damage most strong enemy unit by 5.", gameBoard);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void deploy(boolean isPlayer) {
		// TODO Auto-generated method stub
		
		if(isPlayer && gameBoard.getAllEnemyCards().size() != 0) {
			Card Strongest = gameBoard.getAllEnemyCards().get(0);
			for(Card c: gameBoard.getAllEnemyCards()) {
				if(Strongest.getPower() < c.getPower())
					Strongest = c;
			}
			int index = gameBoard.getAllEnemyCards().indexOf(Strongest);
			gameBoard.getAllEnemyCards().get(index).damage(5);
			
		}else if(gameBoard.getAllAlliedCards().size() != 0){
			Card Strongest = gameBoard.getAllAlliedCards().get(0);
			for(Card c: gameBoard.getAllAlliedCards()) {
				if(Strongest.getPower() < c.getPower())
					Strongest = c;
			}
			int index = gameBoard.getAllAlliedCards().indexOf(Strongest);
			gameBoard.getAllAlliedCards().get(index).damage(5);
			
			
		}



		
	}

	@Override
	public void additionalP(boolean isPlayer) {
		// TODO Auto-generated method stub
		
	}

}
