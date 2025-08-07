package CB.CardPack;
import java.util.Random;

import CB.Card;
import CB.GameBoard;

public class Wizard extends Card{



	public Wizard(GameBoard gameBoard) {
		super("Dark Wizard", "WIZARD", 3, "A sinister and enigmatic wizard, whispering curses in the shadows.", "Deploy: Damage 5 random enemy units by 1.", gameBoard);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void deploy(boolean isPlayer) {
		// TODO Auto-generated method stub
		Random rn = new Random();
		for(int i = 0; i < 5; i++) {
			
			if(isPlayer && gameBoard.getAllEnemyCards().size() != 0) {
				int rand = rn.nextInt(gameBoard.getAllEnemyCards().size());
				gameBoard.getAllEnemyCards().get(rand).damage(1);
				
				
			}else if(!isPlayer  && gameBoard.getAllAlliedCards().size()!=0) {
				int rand = rn.nextInt(gameBoard.getAllAlliedCards().size());
				gameBoard.getAllAlliedCards().get(rand).damage(1);
			}

			
		}

		
	}

	@Override
	public void additionalP(boolean isPlayer) {
		// TODO Auto-generated method stub
		
	}

}
