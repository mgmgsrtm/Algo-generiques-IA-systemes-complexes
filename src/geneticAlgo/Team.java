package geneticAlgo;

import java.util.ArrayList;

class Team {
	
	ArrayList<Player> players;
	int totalValue;
	int totalCost;
	
	public Team() {
	    players = new ArrayList<Player>();
	    totalValue = 0;
	    totalCost = 0;
	}
	
	// 選手を追加
	public void addPlayer(Player p) {
	    players.add(p);
	    totalValue += p.value;
	    totalCost += p.cost;
	}
	
	// チームが予算制約内かチェック
	public boolean isValid(int budget) {
	    return players.size() == 5 && totalCost <= budget;
	}
	
	public String toString() {
	    StringBuilder sb = new StringBuilder();
	    sb.append("Team[Value=" + totalValue + ", Cost=" + totalCost + ", Players=");
	    for (Player p : players) {
	        sb.append(p.name + " ");
	    }
	    sb.append("]");
	    return sb.toString();
	}

}