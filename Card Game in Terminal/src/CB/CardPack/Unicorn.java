package CB.CardPack;
import CB.Card;
import CB.GameBoard;

public class Unicorn extends Card{



	public Unicorn(GameBoard gameBoard) {
		super("Unicorn", "UNIC", 2, " A majestic and mythical being that we have no idea WTH it doing here.", "Deploy: Boost all allied units by 2.", gameBoard);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void deploy(boolean isPlayer) {

		if(!isPlayer && gameBoard.getAllEnemyCards().size() != 0) {
			
			for(Card c: gameBoard.getAllEnemyCards()) 
				c.boost(2);
			
			
		}else if(isPlayer  && gameBoard.getAllAlliedCards().size()!=0) {
			for(Card c: gameBoard.getAllAlliedCards()) 
				c.boost(2);
			
		}

	}

	@Override
	public void additionalP(boolean isPlayer) {
		// TODO Auto-generated method stub
		
	}

}
