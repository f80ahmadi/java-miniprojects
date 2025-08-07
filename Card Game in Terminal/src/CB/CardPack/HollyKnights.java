package CB.CardPack;
import CB.Card;
import CB.GameBoard;

public class HollyKnights extends Card{



	public HollyKnights(GameBoard gameBoard) {
		super("Holly Knights", "KNIGT", 4, "Devout warriors of righteousness and divine protection.", " Boost all units in this line by 2.", gameBoard);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void deploy(boolean isPlayer) {
		// TODO Auto-generated method stub
		for(int i = 0; i < 4; i++) {
			for(int j = 0; j < 4; j++) {
				
				if(gameBoard.gameBoardCards[i][j] != null && gameBoard.gameBoardCards[i][j].equals(this)) {
						break;
						
				}
				gameBoard.gameBoardCards[i][0].boost(2);
				gameBoard.gameBoardCards[i][1].boost(2);
				gameBoard.gameBoardCards[i][2].boost(2);
				gameBoard.gameBoardCards[i][3].boost(2);
				break;

				
			}
		}
	}

	@Override
	public void additionalP(boolean isPlayer) {
		// TODO Auto-generated method stub
		
	}

}
