package CB;
public abstract class Card {
	private String name;
	private String nickname;
	private int power;
	private String info;
	private String deploy_info;
	private String Type = "Normal";
	
	protected GameBoard gameBoard;

	
	public Card(String name, String nickname, int power, String info, String deploy_info,GameBoard gameBoard) {
		super();
		this.name = name;
		this.nickname = nickname;
		this.power = power;
		this.info = info;
		this.deploy_info = deploy_info;
		this.gameBoard = gameBoard;
	}


	
	public String getName() {
		return this.name;
	}


	public String getNickname() {
		return this.nickname;
	}


	public int getPower() {
		return this.power;
	}

	

	public void setPower(int power) {
		this.power = power;
	}


	public void setNickName(String nickname) {
		this.nickname = nickname;
	}

	public String getInfo() {
		return this.info;
	}


	public String getDeploy_info() {
		return this.deploy_info;
	}


	public abstract void deploy(boolean isPlayer);
	
	public abstract void additionalP(boolean isPlayer);

    public void damage(int damage) {
    	
    	if(!this.getNickname().equals("MRR")) {
        	power -= damage;
        	if(this.power <= 0) {
        		for(int i = 0; i < 4; i++) {
        			for(int j = 0; j < 4; j++) {
        				if(gameBoard.gameBoardCards[i][j] != null && gameBoard.gameBoardCards[i][j].equals(this)) {
        					gameBoard.gameBoardCards[i][j] = null;
        					
        				}
        			}
        		}

            }
    		
    	}

    }
    
    public void boost(int boost) {
        power += boost;
    }



	public String getType() {
		return Type;
	}



	public void setType(String type) {
		Type = type;
	}

	

}
