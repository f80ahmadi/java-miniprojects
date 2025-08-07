package CB;
import CB.console.GameBoardConsole;
import CB.CardPack.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException; 
import java.util.Random;
import java.util.Scanner;

public class Main implements GameBoard {
	

	 public static final String RESET = "\033[0m"; 

	 public static final String BLACK = "\033[0;30m";   
	 public static final String YELLOW = "\033[0;33m";  
	 public static final String CYAN = "\033[0;36m";    
	    

	
	private final GameBoardConsole gameBoardConsole = new GameBoardConsole(gameBoardCards);
	static Scanner input = new Scanner(System.in);
	public static int round = 3;
	static boolean playerTurn = true;
	static int playerScore = 0, pcScore = 0, rWon = 0, rWonPC = 0;
	static boolean Passed = false;
	
	static ArrayList <Card> playerCards = new ArrayList<Card>();
	static ArrayList <Card> enemyHand = new ArrayList<Card>();

	static Random rn = new Random();
	



	@Override
    public ArrayList<Card> getAllEnemyCards() {
		enemyCards.clear();
        for (int i = 0; i < 4; i++) {
            if (gameBoardCards[0][i] != null)
                enemyCards.add(gameBoardCards[0][i]);
            if (gameBoardCards[1][i] != null)
                enemyCards.add(gameBoardCards[1][i]);
        }
        return enemyCards;
    }
	
	@Override
    public ArrayList<Card> getAllAlliedCards() {
    	alliedCards.clear();
        for (int i = 0; i < 4; i++) {
            if (gameBoardCards[2][i] != null)
                alliedCards.add(gameBoardCards[2][i]);
            if (gameBoardCards[3][i] != null)
                alliedCards.add(gameBoardCards[3][i]);
        }
        return alliedCards;
    }
	
	public static void main(String[] args) throws FileNotFoundException {
		
		CreateFile();
		new Main();
		
	}
	
	public Main() throws FileNotFoundException {

        int rand = 0;
        File file = new File("gamedata.txt");

        boolean re = false;
        if (file.length() != 0) {
    		restart();
    		re = true;
    		if(round < 3)
    			CardDis(5); 	
        }else {
            CardDis(10); 	
        }
        
        
		while(round != 0) {
			
			//for each round
			while( !Passed && (playerCards.size() + enemyHand.size() != 0 ) ) {
				
				
				for(int i = 0; i < 4; i++) {
					for(int j = 0; j < 4; j++) {
						if(gameBoardCards[i][j] != null){
							gameBoardCards[i][j].additionalP(playerTurn);
						}

					}
				}
				
				re = false;
		        gameBoardConsole.print();
		        System.out.println("Rounds left: " + round);
		        System.out.println("PlayerScore: " + playerScore + " PC Score: " + pcScore);
		        System.out.println("Rounds won by player: " + rWon + " Rounds won by pc: " + rWonPC);
		        System.out.println("\n \n \nYour Cards:");
     
		        //saving
		        save();

                
				//------------------player-------------------
		        playerTurn = true;
		        if(playerCards.size() == 0) {
		        	playerTurn = false;
		        }
		        while(playerTurn) {
					//print cards 
					int k = 0;
					for(Card pcards: playerCards) {
						System.out.print(k+".");
						if(pcards.getType().equals("Silver")) {
							System.out.println( CYAN + pcards.getNickname() + "\n" + pcards.getName() + "\n" + "Pow:" + pcards.getPower() + "\n" +
						pcards.getInfo() + "\n" +  pcards.getDeploy_info() + RESET );
	
						}else if(pcards.getType().equals("Gold")) {
							System.out.println(YELLOW + pcards.getNickname() + "\n" + pcards.getName() + "\n" + "Pow: "+ pcards.getPower() + "\n" +
									pcards.getInfo() + "\n" +  pcards.getDeploy_info() + RESET );
	
						}else {
							System.out.println( BLACK + pcards.getNickname() + "\n" + pcards.getName() + "\n" + "Pow: " + pcards.getPower() + "\n" +
									pcards.getInfo() + "\n" +  pcards.getDeploy_info() +  RESET);
							
						}

						System.out.println();

						k++;
					}

				
					System.out.println("Enter Card number + board index");
					String in = input.next();
					

					//check input
					if(in.equalsIgnoreCase("p")) {
						Passed = true;
						playerTurn = false;
						rWonPC += 1;
					}else {
						int col = -1;
						switch(in.charAt(2)) {
						case 'Q':
							col = 0;
							break;
						case 'W':
							col = 1;
							break;
						case 'E':
							col = 2;
							break;
						case 'R':
							col = 3;
							break;
						default:
							break;
						}
						
						int row = Character.getNumericValue(in.charAt(1))-1;
						int Cindex = Character.getNumericValue(in.charAt(0));
						
						//checkforvalidity
			        	if(col == -1 || ( row != 2 && row != 3)) {
							System.out.println("INVALID INPUT.");
						}else {
							gameBoardCards[row][col] = playerCards.get(Cindex);
							
						
							playerCards.get(Cindex).deploy(true);
							playerCards.remove(Cindex);
							playerTurn = false;
							
						}


				}
		        }
				//----------------------pc----------------------
		        
				//computer randomly chooses a card
		        if(!Passed || enemyHand.size() != 0 ) {
					rand =  rn.nextInt(enemyHand.size());
					gameBoardCards[rn.nextInt(2)][rn.nextInt(4)] = enemyHand.get(rand);
					enemyHand.get(rand).deploy(false);
					enemyHand.remove(rand);
		        	
		        }
		        		
			}
			//round ended
			round--;
			
			if(!Passed) {
				//calculate score
				for(int i = 0; i < 4; i++) {
					for(int j = 0; j < 4; j++) {
						
						if(gameBoardCards[i][j] != null) {
							if( i < 2) {
								pcScore += gameBoardCards[i][j].getPower();
							}else {
								playerScore += gameBoardCards[i][j].getPower();
							}
							
						}

					}
				}
				
				if(pcScore > playerScore) {
					rWonPC++;
				}else if(playerScore > pcScore) {
					rWon++;
				}else {
					rWon++;
					rWonPC++;
				}
				
			}

			Passed = false;
			playerScore = 0;
			pcScore = 0;
			
			//clear gameboard
			for(int i = 0; i < 4; i++) {
				for(int j = 0; j < 4; j++) {
					gameBoardCards[i][j] = null;
				}
			}
			
			//give 3 new random cards to each player
			CardDis(3);

			
		}
		
		//game end --- dictate winner or loser
		if(rWon > rWonPC) {
			System.out.println("YOU WIN");
		}else {
			System.out.println("PC WIN");	

		}
	}
	
	

	
	
	public void CardDis(int num) { 
		int rand;
		for(int i = 0; i < num; i++) {
			
			//player
			switch(rn.nextInt(14)) {	
			case 0:
				playerCards.add(new PoorSoldiers(this));
				break;
			case 1:
				playerCards.add(new Giant(this));
				break;
			case 2:
				playerCards.add(new Archers(this));
				break;
			case 3:
				playerCards.add(new Legolas(this));
				break;
			case 4:
				playerCards.add(new Dracula(this));
				break;
			case 5: 
				playerCards.add(new Phoenix(this));
				break;
			case 6:
				playerCards.add(new Golem(this));
				break;
			case 7:
				playerCards.add(new HollyKnights(this));
				break;
			case 8:
				playerCards.add(new Unicorn(this));
				break;
			case 9:
				playerCards.add(new Wizard(this));
			case 10:
				playerCards.add(new Yghern(this));
				break;
			case 11:
				playerCards.add(new Griffin(this));
				break;
			case 12:
				playerCards.add(new Mirror(this));
				break;
					
				
			default:
				break;
			
			}
			
			//enemy
			switch(rn.nextInt(12)) {
			case 0:
				enemyHand.add(new PoorSoldiers(this));
				break;
			case 1:
				enemyHand.add(new Giant(this));
				break;
			case 2:
				enemyHand.add(new Archers(this));
				break;
			case 3:
				enemyHand.add(new Legolas(this));
				break;
			case 4:
				enemyHand.add(new Dracula(this));
				break;
			case 5: 
				enemyHand.add(new Phoenix(this));
				break;
			case 6:
				enemyHand.add(new Golem(this));
				break;
			case 7:
				enemyHand.add(new HollyKnights(this));
				break;
			case 8:
				enemyHand.add(new Unicorn(this));
				break;
			case 9:
				enemyHand.add(new Wizard(this));
			case 10:
				enemyHand.add(new Yghern(this));
				break;
			case 11:
				enemyHand.add(new Griffin(this));
				break;
			case 12:
				enemyHand.add(new Mirror(this));
					
				
				
			default:
				break;
			
			}

			
		}
	}
	
	
	
	
	/////////////////////////////File Management//////////////////////////////////////
	
	public static void CreateFile() {
	    try {
	        File myObj = new File("gamedata.txt");
	        if (myObj.createNewFile()) {
	          System.out.println("File created: " + myObj.getName());
	        } else {
	          System.out.println("File already exists.");
	        }
	      } catch (IOException e) {
	        System.out.println("An error occurred.");
	        e.printStackTrace();
	      }
	}
	
	public void save() {
		try {
		      FileWriter myWriter = new FileWriter("gamedata.txt");
		      

		       for(int i = 0; i < 4; i++) {
		    	   for(int j = 0; j < 4; j++) {
		    		   if(gameBoardCards[i][j] != null) {
					    	myWriter.write(gameBoardCards[i][j].getNickname() + " ");

		    			   
		    		   }else {
					    	myWriter.write("null" + " ");

		    			   
		    		   }
		    	   }
			       myWriter.write(System.getProperty( "line.separator" ));

		       }
		        
		      myWriter.write(String.valueOf(round) +" " + String.valueOf(rWon) +" " + String.valueOf(rWonPC) +" " + String.valueOf(playerScore) +" " + String.valueOf(pcScore) + " " + String.valueOf(playerTurn? 1 : 0));

			  myWriter.write(System.getProperty( "line.separator" ));

		      for(Card c: this.enemyHand) {
		    	  myWriter.write(c.getName() + " ");
		    	  
		      }
		      
		      myWriter.write(System.getProperty( "line.separator" ));

		      for(Card c: this.playerCards) {
		    	  myWriter.write(c.getName() + " ");
		    	  
		      }
		      
		       myWriter.write(System.getProperty( "line.separator" ));

		      
		       
		      myWriter.close();
		    } catch (IOException e) {
		      System.out.println("An error occurred.");
		      e.printStackTrace();
		    }
		  
	}
	
	
	public void restart() throws FileNotFoundException {
		

        File file = new File("gamedata.txt");
	    Scanner scan = new Scanner(file);


        if (file.length() != 0) {
        	/////line 1 to 4 = gameboard
        		String name;
        	        for(int i=0; i< 4;  i++) {
        	          for(int j=0; j< 4; j++) {
        	        	  name = scan.next();
        	        	  if(!name.equals("null")) {
        	        		  if(name.equals("SLDRS")){
        	        			  gameBoardCards[i][j] = new PoorSoldiers(this);  
        	        		  }else if(name.equals("GIANT")){
        	        			  gameBoardCards[i][j] = new Giant(this);  
        	        		  }else if(name.equals("ARCHS")){
        	        			  gameBoardCards[i][j] = new Archers(this);  
        	        		  }else if(name.equals("LEGOL")){
        	        			  gameBoardCards[i][j] = new Legolas(this);  
        	        		  }else if(name.equals("GRIFF")){
        	        			  gameBoardCards[i][j] = new Griffin(this);  
        	        		  }else if(name.equals("DRACL")){
        	        			  gameBoardCards[i][j] = new Dracula(this);  
        	        		  }else if(name.equals("GOLEM")){
        	        			  gameBoardCards[i][j] = new Golem(this);  
        	        		  }else if(name.equals("KNIGT")){
        	        			  gameBoardCards[i][j] = new HollyKnights(this);  
        	        		  }else if(name.equals("PHOEN")){
        	        			  gameBoardCards[i][j] = new Phoenix(this);  
        	        		  }else if(name.equals("UNIC")){
        	        			  gameBoardCards[i][j] = new Unicorn(this);  
        	        		  }else if(name.equals("WIZARD")){
        	        			  gameBoardCards[i][j] = new Wizard(this);  
        	        		  }else if(name.equals("YGHRN")){
        	        			  gameBoardCards[i][j] = new Yghern(this);  

        	        		  }else {
        	        			  gameBoardCards[i][j] = new Mirror(this);  

        	        			  
        	        		  }
        	        	  }
        	          }
        	        }
        	     
        	     int k = 0;
        	     while(k<6) {
        	    	 int val = Integer.valueOf(scan.next());
        	    	 
            	     switch(k) {
            	     case 0:
            	    	 round = val;
            	    	 break;
            	     case 1:
            	    	 rWon = val;
            	    	 break;
            	     case 2:
            	    	 rWonPC = val;
            	    	 break;
            	     case 3:
            	    	 playerScore = val;
            	    	 break;
            	     case 4:
            	    	 pcScore = val;
            	    	 break;
            	     case 5:
            	    	 playerTurn = (val != 0);
            	    	 
            	     
            	     }
            	     k++;
        	    	 
        	     }

        	     scan.close();
        	     
	}
        
	}
	
	

	
		
}

