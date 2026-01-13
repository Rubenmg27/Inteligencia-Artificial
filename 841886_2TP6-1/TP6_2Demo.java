package aima.gui.demo.search;

import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import aima.core.agent.Action;
import aima.core.environment.Canibales.CanibalesBoard;
import aima.core.environment.Canibales.CanibalesFunctionFactory;
import aima.core.environment.Canibales.CanibalesGoalTest;
import aima.core.environment.Canibales.ManhattanHeuristicFunctionCanibales;
import aima.core.environment.eightpuzzle.ManhattanHeuristicFunction2;
import aima.core.environment.fifteenpuzzle.FifteenPuzzleBoard;
import aima.core.environment.fifteenpuzzle.FifteenPuzzleFunctionFactory;
import aima.core.environment.fifteenpuzzle.FifteenPuzzleGoalTest;
import aima.core.environment.fifteenpuzzle.ManhattanHeuristicFunctionFifteenPuzzle;
import aima.core.search.framework.GraphSearch;
import aima.core.search.framework.Problem;
import aima.core.search.framework.Search;
import aima.core.search.framework.SearchAgent;
import aima.core.search.informed.AStarEvaluationFunction;
import aima.core.search.informed.AStarSearch;
import aima.core.search.informed.IterativeDeepeningAStartSearch;
import aima.core.search.informed.RecursiveBestFirstSearch;
import aima.core.search.uninformed.BreadthFirstSearch;
import aima.core.search.uninformed.DepthFirstSearch;

/**
 * @author Ravi Mohan
 * 
 */

public class TP6_2Demo {

	public static void main(String[] args) {
		System.out.println("   Problem|     Depth|         Gener.|         Expand|         Q.Size|          MaxQS|      tiempo ms|");
		Problem problemC=new Problem(new CanibalesBoard(),CanibalesFunctionFactory.getActionsFunction(),CanibalesFunctionFactory.getResultFunction(),new CanibalesGoalTest());
		Search(problemC,new DepthFirstSearch(new GraphSearch()),"dfs.MC");
		Search(problemC,new AStarSearch(new GraphSearch(),new ManhattanHeuristicFunctionCanibales()),"A*.MC");
		Search(problemC,new BreadthFirstSearch(new GraphSearch()),"MC.BFS");
		Search(problemC,new RecursiveBestFirstSearch(new AStarEvaluationFunction(new ManhattanHeuristicFunctionCanibales())),"RBFS.MC");
		Search(problemC,new IterativeDeepeningAStartSearch(new AStarEvaluationFunction(new ManhattanHeuristicFunctionCanibales())),"IDA*.MC");
		
		FifteenPuzzleBoard board;
		board=GenerateInitialFifteenPuzzleBoard.random(20);
		Problem problemF=new Problem(board,FifteenPuzzleFunctionFactory.getActionsFunction(),FifteenPuzzleFunctionFactory.getResultFunction(),new FifteenPuzzleGoalTest());
		
		Search(problemF,new AStarSearch(new GraphSearch(),new ManhattanHeuristicFunctionFifteenPuzzle()),"A*-15p");
		Search(problemF,new RecursiveBestFirstSearch(new AStarEvaluationFunction(new ManhattanHeuristicFunctionFifteenPuzzle())),"RBFS-15p");
		Search(problemF,new IterativeDeepeningAStartSearch(new AStarEvaluationFunction(new ManhattanHeuristicFunctionFifteenPuzzle())),"IDA*-15p");
	}

	private static void Search(Problem p,Search search,String nombre) {
		System.out.printf("%10s|",nombre);
		try {
			long ti=System.currentTimeMillis();
			SearchAgent agent = new SearchAgent(p, search);
			ti=System.currentTimeMillis()-ti;
			String pathcostM =agent.getInstrumentation().getProperty("pathCost");
			int depth;
			if (pathcostM!=null) depth = (int)Float.parseFloat(pathcostM);
			else depth = 0;
			int generatedNodes;
			if (agent.getInstrumentation().getProperty("nodesGenerated")==null) generatedNodes= 0;
			else generatedNodes =(int)Float.parseFloat(agent.getInstrumentation().getProperty("nodesGenerated"));
			int expandedNodes;
			if (agent.getInstrumentation().getProperty("nodesExpanded")==null) expandedNodes= 0;
			else expandedNodes =(int)Float.parseFloat(agent.getInstrumentation().getProperty("nodesExpanded"));
			int queueSize;
			if (agent.getInstrumentation().getProperty("queueSize")==null) queueSize=0;
			else queueSize = (int)Float.parseFloat(agent.getInstrumentation().getProperty("queueSize"));
			int maxQueueSize;
			if (agent.getInstrumentation().getProperty("maxQueueSize")==null) maxQueueSize= 0;
			else maxQueueSize =(int)Float.parseFloat(agent.getInstrumentation().getProperty("maxQueueSize"));
			System.out.printf("%10s|%15s|%15s|%15s|%15s|%15s|\n",depth,generatedNodes,expandedNodes,queueSize,maxQueueSize,ti);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}



}