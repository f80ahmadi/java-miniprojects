package CB.CardPack;

import CB.Card;
import CB.GameBoard;

public class Golem extends Card{



	public Golem(GameBoard gameBoard) {
		super("Golem", "GOLEM", 5, "A mighty and formidable creature formed of solid stone.", "Deploy: Boost adjust (right and left) units by 2.", gameBoard);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void deploy(boolean isPlayer) {
		// TODO Auto-generated method stub
		for(int i = 0; i < 4; i++) {
			for(int j = 0; j < 4; j++) {
				if(gameBoard.gameBoardCards[i][j] != null && gameBoard.gameBoardCards[i][j].equals(this)) {
					if(j > 0 && gameBoard.gameBoardCards[i][j-1] != null)
						gameBoard.gameBoardCards[i][j-1].boost(2);
					if(j < 3 && gameBoard.gameBoardCards[i][j+1] != null)
						gameBoard.gameBoardCards[i][j+1].boost(2);
					break;
						
					
				}

				
			}
		}
		

		
	}

	@Override
	public void additionalP(boolean isPlayer) {
		// TODO Auto-generated method stub
		
	}

}
