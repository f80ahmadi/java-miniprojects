package CB.CardPack;
import CB.Card;
import CB.GameBoard;

public class Archers extends Card{



	public Archers(GameBoard gameBoard) {
		super("Not Poor Archers", "ARCHRS", 2, "Skilled marksmen with deadly precision.", "Deploy: Damage the weakest enemy unit by 3", gameBoard);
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
			int index = gameBoard.getAllEnemyCards().indexOf(Weakest);
			gameBoard.getAllEnemyCards().get(index).damage(3);
			
		}else if(gameBoard.getAllAlliedCards().size() != 0){
			Card Weakest = gameBoard.getAllAlliedCards().get(0);
			for(Card c: gameBoard.getAllAlliedCards()) {
				if(Weakest.getPower() > c.getPower())
					Weakest = c;
			}
			int index = gameBoard.getAllAlliedCards().indexOf(Weakest);
			gameBoard.getAllAlliedCards().get(index).damage(3);
			
			
		}

	}

	@Override
	public void additionalP(boolean isPlayer) {
		// TODO Auto-generated method stub
		
	}
		
	



}
