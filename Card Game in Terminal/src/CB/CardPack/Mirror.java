package CB.CardPack;
import java.util.Random;
import java.util.Scanner;

import CB.Card;
import CB.GameBoard;
//silver
public class Mirror extends Card{

	private int turnsleft;
	
	
	public Mirror(GameBoard gameBoard) {
		super("Mirror", "MRR", 0, "Mirros player move", "After 2 turns, turns into one of the players cards.", gameBoard);
	}

	public int getTurnsleft() {
		return turnsleft;
	}

	public void setTurnsleft(int turnsleft) {
		this.turnsleft = turnsleft;
	}
	
	@Override
	public void deploy(boolean isPlayer) {
		// TODO Auto-generated method stub
		this.setTurnsleft(2);
		
	}



	@Override
	public void additionalP(boolean isPlayer) {
		this.setTurnsleft(this.getTurnsleft()-1);
		if(getTurnsleft() == 0) {
			Random rn = new Random();

			if(isPlayer && gameBoard.getAllEnemyCards().size() != 0) {
				int rand = rn.nextInt(gameBoard.getAllEnemyCards().size());
				Card newC = gameBoard.getAllEnemyCards().get(rand);
				this.setPower(newC.getPower());
				this.setNickName(newC.getNickname());
				
			}else if(!isPlayer  && gameBoard.getAllAlliedCards().size()!=0) {
				int rand = rn.nextInt(gameBoard.getAllAlliedCards().size());
				Card newC = gameBoard.getAllAlliedCards().get(rand);
			}

		}
		
		
	}


	
	
}