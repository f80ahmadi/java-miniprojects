package CB.CardPack;

import CB.Card;
import CB.GameBoard;

public class Yghern extends Card{



	public Yghern(GameBoard gameBoard) {
		super("Yghern", "YGHRN", 3, "An ancient and unstoppable force, master of cautious execution.", "Deploy: Destroy the weakest enemy unit.", gameBoard);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void deploy(boolean isPlayer) {
		// TODO Auto-generated method stub
		if(isPlayer && gameBoard.getAllEnemyCards().size() != 0) {
			Card Weakest = gameBoard.getAllEnemyCards().get(0);
			for(Card c: gameBoard.getAllEnemyCards()) {
				if(Weakest.getPower() > c.getPower())
					Weakest = c;
			}
			int d = Weakest.getPower();
			int index = gameBoard.getAllEnemyCards().indexOf(Weakest);
			gameBoard.getAllEnemyCards().get(index).damage(d);
			
		}else if(gameBoard.getAllAlliedCards().size() != 0){
			Card Weakest = gameBoard.getAllAlliedCards().get(0);
			for(Card c: gameBoard.getAllAlliedCards()) {
				if(Weakest.getPower() > c.getPower())
					Weakest = c;
			}
			int d = Weakest.getPower();
			int index = gameBoard.getAllAlliedCards().indexOf(Weakest);
			gameBoard.getAllAlliedCards().get(index).damage(d);
			
			
		}

		
	}

	@Override
	public void additionalP(boolean isPlayer) {
		// TODO Auto-generated method stub
		
	}

}
