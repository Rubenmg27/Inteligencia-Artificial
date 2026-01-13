package aima.gui.demo.search;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import aima.core.agent.Action;
import aima.core.environment.nqueens.AttackingPairsHeuristic;
import aima.core.environment.nqueens.NQueensBoard;
import aima.core.environment.nqueens.NQueensFitnessFunction;
import aima.core.environment.nqueens.NQueensFunctionFactory;
import aima.core.environment.nqueens.NQueensGoalTest;
import aima.core.search.framework.Problem;
import aima.core.search.framework.SearchAgent;
import aima.core.search.local.GeneticAlgorithm;
import aima.core.search.local.HillClimbingSearch;
import aima.core.search.local.Individual;
import aima.core.search.local.Scheduler;
import aima.core.search.local.SimulatedAnnealingSearch;


/**
 * @author Ravi Mohan
 * 
 */

public class NQueensPractica3 {

	private static final int _boardSize = 8;
	
	public static void main(String[] args) {

		nQueensHillClimbingSearch_Statistics(10000);
		nQueensRandomRestartHillClimbing();
		nQueensSimulatedAnnealingSearch_Statistics(10000);
		nQueensSimulatedAnnealingRestart();
		nQueensGeneticAlghorithmSearch();
		
	}


	private static void nQueensHillClimbingSearch_Statistics(int numExperiments) {
		int fallos=0,exitos=0,pasos_fallo=0,pasos_exito=0;
		System.out.printf("NQueens HillClimbing con %d estados iniciales diferentes -->\n",numExperiments);
		try {
			for(int i=0;i<numExperiments;i++) {
				NQueensBoard board= new NQueensBoard(_boardSize);
				board.GenerateRandom();
				Problem problem = new Problem(board,
						NQueensFunctionFactory.getCActionsFunction(),
						NQueensFunctionFactory.getResultFunction(),
						new NQueensGoalTest());
				HillClimbingSearch search = new HillClimbingSearch(
						new AttackingPairsHeuristic());
				SearchAgent agent = new SearchAgent(problem, search);
				if(search.getOutcome().toString()=="SOLUTION_FOUND") {
					exitos++;
					pasos_exito+=agent.getActions().size();
				}
				else if (search.getOutcome().toString()=="FAILURE"){
					fallos++;
					pasos_fallo+=agent.getActions().size();
				}
			}
			System.out.printf("Fallos: %.2f\n",(double)fallos/numExperiments*100);
			System.out.printf("Coste medio fallos: %.2f\n",(double)pasos_fallo/fallos);
			System.out.printf("Exitos: %.2f\n",(double)exitos/numExperiments*100);
			System.out.printf("Coste medio exitos: %.2f\n",(double)pasos_exito/exitos);
		}catch(Exception e){
			e.printStackTrace();
		}
	}

	private static void nQueensRandomRestartHillClimbing() {
		int intentos=0,pasos_fallo=0,pasos_exito=0;
		boolean exito=false;
		try {
			while(!exito) {
				NQueensBoard board= new NQueensBoard(_boardSize);
				board.GenerateRandom();
				Problem problem = new Problem(board,
						NQueensFunctionFactory.getCActionsFunction(),
						NQueensFunctionFactory.getResultFunction(),
						new NQueensGoalTest());
				HillClimbingSearch search = new HillClimbingSearch(
						new AttackingPairsHeuristic());
				SearchAgent agent = new SearchAgent(problem, search);
				intentos++;
				if(search.getOutcome().toString()=="SOLUTION_FOUND") {
					pasos_exito+=agent.getActions().size();
					exito=true;
					System.out.println("Search Outcame="+search.getOutcome().toString());
					System.out.println("Final State=");
					System.out.println(search.getLastSearchState());
					System.out.printf("Numero de intentos=%d\n",intentos );
					System.out.printf("Coste medio fallos=%d\n",pasos_fallo/(intentos-1) );
					System.out.printf("Coste éxito=%d\n",(pasos_fallo+pasos_exito) );
					System.out.printf("Coste medio Exitos=%d\n",pasos_exito );
				}else if(search.getOutcome().toString()=="FAILURE"){
					pasos_fallo+=agent.getActions().size();
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	
	private static void nQueensSimulatedAnnealingSearch_Statistics(int numExperiments) {
		int fallos=0,exitos=0,pasos_fallo=0,pasos_exito=0;
		int k=10,limit=500;
		double lam=0.1;
		System.out.printf("\nNQueensDemo Simulated Annealing con %d estados iniciales diferentes --> \n",numExperiments);
		try {
			Scheduler scheduler = new Scheduler(k,lam,limit);
			System.out.printf("\nParámetros Scheduler: Scheduler (%d,%f,%d);\n",k,lam,limit);
			for (int i=0;i<numExperiments;i++) {
				NQueensBoard board= new NQueensBoard(_boardSize);
				board.GenerateRandom();
				Problem problem = new Problem(board,
						NQueensFunctionFactory.getCActionsFunction(),
						NQueensFunctionFactory.getResultFunction(),
						new NQueensGoalTest());
				SimulatedAnnealingSearch search = new SimulatedAnnealingSearch(
						new AttackingPairsHeuristic(),scheduler);
				SearchAgent agent = new SearchAgent(problem, search);
				if(search.getOutcome().toString()=="SOLUTION_FOUND") {
					exitos++;
					pasos_exito+=agent.getActions().size();
				}
				else {
					fallos++;
					pasos_fallo+=agent.getActions().size();
				}
			}
			System.out.printf("Fallos: %.2f\n",(double)fallos/numExperiments*100);
			System.out.printf("Coste medio fallos: %.2f\n",(double)pasos_fallo/fallos);
			System.out.printf("Exitos: %.2f\n",(double)exitos/numExperiments*100);
			System.out.printf("Coste medio exitos: %.2f\n",(double)pasos_exito/exitos);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private static void nQueensSimulatedAnnealingRestart() {
		int intentos=0,pasos_fallo=0,pasos_exito=0;
		boolean exito=false;
		int k=10,limit=500;
		double lam=0.1;
		try {
			Scheduler scheduler = new Scheduler(k,lam,limit);
			while(!exito) {
				NQueensBoard board= new NQueensBoard(_boardSize);
				board.GenerateRandom();
				Problem problem = new Problem(board,
						NQueensFunctionFactory.getCActionsFunction(),
						NQueensFunctionFactory.getResultFunction(),
						new NQueensGoalTest());
				SimulatedAnnealingSearch search = new SimulatedAnnealingSearch(
						new AttackingPairsHeuristic(),scheduler);
				SearchAgent agent = new SearchAgent(problem, search);
				intentos++;
				if(search.getOutcome().toString()=="SOLUTION_FOUND") {
					pasos_exito+=agent.getActions().size();
					exito=true;
					System.out.println("Search Outcame="+search.getOutcome().toString());
					System.out.println("Final State=");
					System.out.println(search.getLastSearchState());
					System.out.printf("Numero de intentos=%d\n",intentos );
					System.out.printf("Número de fallos=%d\n",(intentos-1) );
					System.out.printf("Coste éxito=%d\n",(pasos_fallo+pasos_exito) );
				}else if(search.getOutcome().toString()=="FAILURE"){
					pasos_fallo+=agent.getActions().size();
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	
	private static void nQueensGeneticAlghorithmSearch() {
		System.out.println("\nGeneticAlgorithm\n");
		try {
			NQueensFitnessFunction fitnessFunction = new NQueensFitnessFunction();
			// Generate an initial population
			Set<Individual<Integer>> population = new HashSet<Individual<Integer>>();
			for (int i = 0; i < 50; i++) {
				population.add(fitnessFunction
						.generateRandomIndividual(_boardSize));
			}

			GeneticAlgorithm<Integer> ga = new GeneticAlgorithm<Integer>(
					_boardSize,
					fitnessFunction.getFiniteAlphabetForBoardOfSize(_boardSize),
					0.15);
			
			// Run till goal is achieved
			Individual<Integer> 
			bestIndividual = ga.geneticAlgorithm(population, fitnessFunction,
					fitnessFunction, 0L);
			
			System.out.printf("Parámetros iniciales:       Población: %d, Probabilidad mutación: 0,15\n",ga.getPopulationSize());
			
			System.out.println("Mejor individuo=\n"
					+ fitnessFunction.getBoardForIndividual(bestIndividual));
			System.out.println("Board Size      = " + _boardSize);
			System.out.println("Fitness         = "
					+ fitnessFunction.getValue(bestIndividual));
			System.out.println("Es objetivo         = "
					+ fitnessFunction.isGoalState(bestIndividual));
			System.out.println("Tamaño de población = " + ga.getPopulationSize());
			System.out.println("Iteraciones       = " + ga.getIterations());
			System.out.println("Tiempo            = "
					+ ga.getTimeInMilliseconds() + "ms.");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	private static void printInstrumentation(Properties properties) {
		Iterator<Object> keys = properties.keySet().iterator();
		while (keys.hasNext()) {
			String key = (String) keys.next();
			String property = properties.getProperty(key);
			System.out.println(key + " : " + property);
		}

	}

	private static void printActions(List<Action> actions) {
		for (int i = 0; i < actions.size(); i++) {
			String action = actions.get(i).toString();
			System.out.println(action);
		}
	}

}