package CB.CardPack;
import java.util.Random;

import CB.Card;
import CB.GameBoard;

public class PoorSoldiers extends Card{



	public PoorSoldiers(GameBoard gameBoard) {
		super("Poor Soldiers", "SLDRS", 3, "Weary and impoverished soldiers, bearing the scars of conflict.", " Deploy: Damage a random enemy unit by 3", gameBoard);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void deploy(boolean isPlayer) {
		Random rn = new Random();
		
		if(isPlayer && gameBoard.getAllEnemyCards().size() != 0) {
			int rand = rn.nextInt(gameBoard.getAllEnemyCards().size());
			gameBoard.getAllEnemyCards().get(rand).damage(3);
			
			
		}else if(!isPlayer  && gameBoard.getAllAlliedCards().size()!=0) {
			int rand = rn.nextInt(gameBoard.getAllAlliedCards().size());
			gameBoard.getAllAlliedCards().get(rand).damage(3);
		}

		
	}

	@Override
	public void additionalP(boolean isPlayer) {
		// TODO Auto-generated method stub
		
	}

}
