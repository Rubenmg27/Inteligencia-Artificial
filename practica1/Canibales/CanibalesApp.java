package aima.gui.demo.search;

import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import aima.core.agent.Action;
import aima.core.environment.Canibales.CanibalesBoard;
import aima.core.environment.Canibales.CanibalesFunctionFactory;
import aima.core.environment.Canibales.CanibalesGoalTest;
import aima.core.environment.eightpuzzle.ManhattanHeuristicFunction;
import aima.core.environment.eightpuzzle.MisplacedTilleHeuristicFunction;
import aima.core.search.framework.GraphSearch;
import aima.core.search.framework.Problem;
import aima.core.search.framework.ResultFunction;
import aima.core.search.framework.Search;
import aima.core.search.framework.SearchAgent;
import aima.core.search.informed.AStarSearch;
import aima.core.search.informed.GreedyBestFirstSearch;
import aima.core.search.local.SimulatedAnnealingSearch;
import aima.core.search.uninformed.BreadthFirstSearch;
import aima.core.search.uninformed.DepthLimitedSearch;
import aima.core.search.uninformed.IterativeDeepeningSearch;

/**
 * @author Ravi Mohan
 * 
 */

public class CanibalesApp {
	static CanibalesBoard initialstate = new CanibalesBoard(
			new int[] {3,3,0,0,0});

	public static void main(String[] args) {
		CanibalesSearch(new BreadthFirstSearch(new GraphSearch()),initialstate,"BFS");
		CanibalesSearch(new DepthLimitedSearch(11),initialstate,"DLS(11)");
		CanibalesSearch(new IterativeDeepeningSearch(),initialstate,"IDLS");
	}

	private static void CanibalesSearch(Search alg,CanibalesBoard Initialstate,String nombre) {
		try {
				System.out.println("Misioneros y canibales " + nombre + " -->");
				
				Problem problem = new Problem(Initialstate, CanibalesFunctionFactory
						.getActionsFunction(), CanibalesFunctionFactory
						.getResultFunction(), new CanibalesGoalTest());
				long ti=System.currentTimeMillis();
				SearchAgent agent = new SearchAgent(problem, alg);
				List <Action> actions= agent.getActions();
				ti=System.currentTimeMillis()-ti;
				String pathcostM =agent.getInstrumentation().getProperty("pathCost");
				int depth;
				if (pathcostM!=null) depth = (int)Float.parseFloat(pathcostM);
				else depth = 0;
				int expandedNodes;
				if (agent.getInstrumentation().getProperty("nodesExpanded")==null) expandedNodes= 0;
				else expandedNodes =(int)Float.parseFloat(agent.getInstrumentation().getProperty("nodesExpanded"));
				int queueSize;
				if (agent.getInstrumentation().getProperty("queueSize")==null) queueSize=0;
				else queueSize = (int)Float.parseFloat(agent.getInstrumentation().getProperty("queueSize"));
				int maxQueueSize;
				if (agent.getInstrumentation().getProperty("maxQueueSize")==null) maxQueueSize= 0;
				else maxQueueSize =(int)Float.parseFloat(agent.getInstrumentation().getProperty("maxQueueSize"));

				System.out.println("pathCost : " + depth);
				System.out.println("nodesExpanded : " + expandedNodes);
				if(nombre=="BFS") {
					System.out.println("queueSize : " + queueSize);
					System.out.println("maxQueueSize : " + maxQueueSize);
				}

				System.out.println("Tiempo : " + ti);
				System.out.println();
				System.out.println("SOLUCIÓN : ");
				System.out.println("GOAL STATE");
				System.out.println("RIBERA-IZQ              BOTE M M M C C C RIBERA-DCH");
				System.out.println("CAMINO ENCONTRADO");
				executeActions(actions,problem);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
		
		public static void executeActions(List<Action> actions, Problem problem) {
			Object initialState = problem.getInitialState();
			ResultFunction resultFunction = problem.getResultFunction();
			Object state = initialState;
			System.out.printf("%20s\t", "INITIAL STATE");
			System.out.println(state);
			for (Action action : actions) {
			 System.out.printf("%20s\t",action.toString());
			 state = resultFunction.result(state, action);
			 System.out.println(state);
			}
			System.out.println();
		}

}