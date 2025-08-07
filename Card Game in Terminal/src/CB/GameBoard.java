package CB;
import java.util.ArrayList;

public interface GameBoard {

    Card[][] gameBoardCards = new Card[4][4];
    ArrayList<Card> enemyCards = new ArrayList<>();
    ArrayList<Card> alliedCards = new ArrayList<>();


    ArrayList<Card> getAllEnemyCards();
    ArrayList<Card> getAllAlliedCards();


}