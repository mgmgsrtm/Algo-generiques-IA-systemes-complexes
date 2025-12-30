package geneticAlgo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;


class GeneticAlgorithm {
	List<Player> allPlayers;
	int budget;
	int populationSize;
	int generations;
	Random rand;
	
	public GeneticAlgorithm(List<Player> players, int budget, int populationSize, int generations) {
	    this.allPlayers = players;
	    this.budget = budget;
	    this.populationSize = populationSize;
	    this.generations = generations;
	    this.rand = new Random();
	}
	
	// 初期集団を生成
	public List<Team> initializePopulation() {
	    List<Team> population = new ArrayList<Team>();
	    while (population.size() < populationSize) {
	        Team t = randomTeam();
	        if (t.isValid(budget)) {
	            population.add(t);
	        }
	    }
	    return population;
	}
	
	// ランダムにチーム生成（人数5人）
	private Team randomTeam() {
	    List<Player> copy = new ArrayList<Player>(allPlayers);
	    Collections.shuffle(copy, rand);
	    Team t = new Team();
	    for (int i = 0; i < 5; i++) {
	        t.addPlayer(copy.get(i));
	    }
	    return t;
	}
	
	// 適応度: チームの合計能力値
	private int fitness(Team t) {
	    return t.totalValue;
	}
	
	// 世代進化（簡易：選択+交叉+突然変異）
	public Team run() {
	    List<Team> population = initializePopulation();
	    Team bestTeam = null;
	    int bestValue = -1;
	
	    for (int gen = 0; gen < generations; gen++) {
	        // 選択: 上位半分
	        Collections.sort(population, Collections.reverseOrder((a, b) -> fitness(a) - fitness(b)));
	        List<Team> newPopulation = new ArrayList<Team>();
	        for (int i = 0; i < populationSize / 2; i++) {
	            newPopulation.add(population.get(i));
	        }
	
	        // 交叉: ランダムに2チーム選び、半分ずつ入れ替え
	        while (newPopulation.size() < populationSize) {
	            Team parent1 = population.get(rand.nextInt(populationSize / 2));
	            Team parent2 = population.get(rand.nextInt(populationSize / 2));
	            Team child = crossover(parent1, parent2);
	            mutate(child);
	            if (child.isValid(budget)) {
	                newPopulation.add(child);
	            }
	        }
	
	        population = newPopulation;
	
	        // ベスト更新
	        for (Team t : population) {
	            if (fitness(t) > bestValue) {
	                bestValue = fitness(t);
	                bestTeam = t;
	            }
	        }
	    }
	    return bestTeam;
	}
	
	// 簡易交叉: 2つの親からランダムに半分ずつ選ぶ
	private Team crossover(Team p1, Team p2) {
	    Team child = new Team();
	    List<Player> temp = new ArrayList<Player>();
	    temp.addAll(p1.players);
	    temp.addAll(p2.players);
	    Collections.shuffle(temp, rand);
	    int count = 0;
	    for (Player pl : temp) {
	        if (!child.players.contains(pl)) {
	            child.addPlayer(pl);
	            count++;
	            if (count >= 5) break;
	        }
	    }
	    return child;
	}
	
	// 簡易突然変異: チーム内の1人をランダムで入れ替え
	private void mutate(Team t) {
	    if (rand.nextDouble() < 0.2) { // 20%の確率で突然変異
	        int idx = rand.nextInt(5);
	        List<Player> remaining = new ArrayList<Player>(allPlayers);
	        remaining.removeAll(t.players);
	        Player newPlayer = remaining.get(rand.nextInt(remaining.size()));
	        Player oldPlayer = t.players.get(idx);
	        t.players.set(idx, newPlayer);
	        t.totalValue = t.totalValue - oldPlayer.value + newPlayer.value;
	        t.totalCost = t.totalCost - oldPlayer.cost + newPlayer.cost;
	    }
	}
	
	
	
	
	public static void main(String[] args) {
	List<Player> players = new ArrayList<Player>();
	players.add(new Player("A", 80, 10));
	players.add(new Player("B", 75, 12));
	players.add(new Player("C", 90, 15));
	players.add(new Player("D", 60, 8));
	players.add(new Player("E", 85, 14));
	players.add(new Player("F", 70, 9));
	players.add(new Player("G", 65, 11));
	players.add(new Player("H", 95, 16));
	players.add(new Player("I", 55, 7));
	players.add(new Player("J", 50, 6));
	
	    int budget = 50;
	    GeneticAlgorithm ga = new GeneticAlgorithm(players, budget, 20, 50);
	    Team best = ga.run();
	    System.out.println("Best team found: " + best);
	}

}