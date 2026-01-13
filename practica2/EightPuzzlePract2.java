package aima.gui.demo.search;

import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import aima.core.environment.eightpuzzle.EightPuzzleBoard;
import aima.core.environment.eightpuzzle.EightPuzzleFunctionFactory;
import aima.core.environment.eightpuzzle.EightPuzzleGoalTest2;
import aima.core.environment.eightpuzzle.ManhattanHeuristicFunction2;
import aima.core.environment.eightpuzzle.MisplacedTilleHeuristicFunction2;
import aima.core.search.framework.GraphSearch;
import aima.core.search.framework.Problem;
import aima.core.search.framework.Search;
import aima.core.search.framework.SearchAgent;
import aima.core.search.framework.TreeSearch;
import aima.core.search.uninformed.BreadthFirstSearch;
import aima.core.search.uninformed.IterativeDeepeningSearch;
import aima.core.search.informed.AStarSearch;
import aima.core.util.math.Biseccion;

/**
 * @author Ravi Mohan
 * 
 */

public class EightPuzzlePract2 {
	
	public static void main(String[] args) {
		EightPuzzleBoard board,goalboard;
		int bfs_nodes, ids_nodes, man_nodes, mis_nodes;
		double bfs_b=0.0,ids_b=0.0, man_b=0.0, mis_b=0.0;
		
		System.out.println("------------------------------------------------------------------------------------------");
		System.out.println("||    ||      Nodos Generados                  ||                  b*                   ||");
		System.out.println("------------------------------------------------------------------------------------------");
		System.out.println("||   d||    BFS  |    IDS  | A*h(1)  | A*h(2)  ||    BFS  |    IDS  | A*h(1)  | A*h(2)  ||");
		System.out.println("------------------------------------------------------------------------------------------");
		System.out.println("------------------------------------------------------------------------------------------");
		for(int i=2;i<=24;i++) {
			bfs_nodes=0;
			ids_nodes=0;
			man_nodes=0;
			mis_nodes=0;
			for(int j=0;j<100;j++) {
				board=GenerateInitialEightPuzzleBoard.randomIni();
				goalboard=GenerateInitialEightPuzzleBoard.random(i,board);
				EightPuzzleGoalTest2 goal=new EightPuzzleGoalTest2();
				goal.setGoal(goalboard);
				Problem problem=new Problem(board,EightPuzzleFunctionFactory.getActionsFunction(),EightPuzzleFunctionFactory.getResultFunction(),goal);
				while(!buscarEstados(problem,i)) {
					goalboard=GenerateInitialEightPuzzleBoard.random(i,board);
					goal.setGoal(goalboard);
					problem=new Problem(board,EightPuzzleFunctionFactory.getActionsFunction(),EightPuzzleFunctionFactory.getResultFunction(),goal);
				}
				//tenemos un par de estados con solucion a la profundidad deseada
				bfs_nodes += eightPuzzleSearch(problem,new BreadthFirstSearch(new GraphSearch()));
				if(i<=10) {
					ids_nodes += eightPuzzleSearch(problem,new IterativeDeepeningSearch());
				}
				mis_nodes += eightPuzzleSearch(problem,new AStarSearch(new GraphSearch(),new MisplacedTilleHeuristicFunction2()));
				man_nodes += eightPuzzleSearch(problem,new AStarSearch(new GraphSearch(),new ManhattanHeuristicFunction2()));
			}
			Biseccion bf=new Biseccion();
			bf.setDepth(i);
			
			bf.setGeneratedNodes(bfs_nodes/100);
			bfs_b=bf.metodoDeBiseccion(1.000001,4.0,1E-12);
			
			bf.setGeneratedNodes(mis_nodes/100);
			mis_b=bf.metodoDeBiseccion(1.000001,4.0,1E-12);
			
			bf.setGeneratedNodes(man_nodes/100);
			man_b=bf.metodoDeBiseccion(1.000001,4.0,1E-12);
			if(i<=10) {
				bf.setGeneratedNodes(ids_nodes/100);
				ids_b=bf.metodoDeBiseccion(1.000001,4.0,1E-12);
				System.out.printf("||%4d||%7d  |%7d  |%7d  |%7d  ||%7.2f  |%7.2f  |%7.2f  |%7.2f  ||\n",i,bfs_nodes/100,ids_nodes/100,mis_nodes/100,man_nodes/100,bfs_b,ids_b,mis_b,man_b);
			} else {
				System.out.printf("||%4d||%7d  |    ---  |%7d  |%7d  ||%7.2f  |    ---  |%7.2f  |%7.2f  ||\n",i,bfs_nodes/100,mis_nodes/100,man_nodes/100,bfs_b,mis_b,man_b);
			}
			
		}
		System.out.println("------------------------------------------------------------------------------------------");
	}

	private static boolean buscarEstados(Problem problem,int depth) {
		try {
			SearchAgent agent = new SearchAgent(problem,new AStarSearch(new GraphSearch(),new ManhattanHeuristicFunction2())); //uso este metodo porque es el que menos nodos genera por lo que sera el mas rapido
			String PathCost=agent.getInstrumentation().getProperty("pathCost");
			int depthAux=(int) Float.parseFloat(PathCost);
			if(depthAux==depth) {
				return true;
			}
			else {
				return false;
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		
	}
	

	private static int eightPuzzleSearch(Problem problem, Search alg) {
		try {
					
				SearchAgent agent = new SearchAgent(problem,alg);
				String nodes_Gen =agent.getInstrumentation().getProperty("nodesGenerated");
				int nodes = (int)Float.parseFloat(nodes_Gen);
				return nodes;
		} catch (Exception e) {
			e.printStackTrace();
			return -1;
		}

	}

}