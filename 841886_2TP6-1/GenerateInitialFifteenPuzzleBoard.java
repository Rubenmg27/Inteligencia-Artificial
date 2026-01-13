package aima.gui.demo.search;

import java.util.HashSet;
//import java.util.Iterator;
import java.util.Random;
import java.util.Set;

import aima.core.environment.fifteenpuzzle.FifteenPuzzleBoard;

/**
 * @author JAB
 * 
 */

public class GenerateInitialFifteenPuzzleBoard {
	
	
	public static FifteenPuzzleBoard randomIni(){
		Random r = new Random();
		FifteenPuzzleBoard board = new FifteenPuzzleBoard(new int[] { 0, 1, 2, 3,
				4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15 });
		for (int i = 0; i < 50; i++) {
			int th = r.nextInt(4);
			if (th == 0) {
				board.moveGapUp();
			}
			if (th == 1) {
				board.moveGapDown();
			}
			if (th == 2) {
				board.moveGapLeft();
			}
			if (th == 3) {
				board.moveGapRight();
			}
		}
		return board;
	}
	
	//devuelve un estado aleatorio de profundidad depth desde 
	// {0, 1, 2, 3, 4, 5, 6, 7, 8} 
	public static FifteenPuzzleBoard random(int depth) {
		 Set<Object> statesGenerated = new HashSet<Object>();
		 //System.out.println("Generating random state");

		Random r = new Random();
		FifteenPuzzleBoard board = new FifteenPuzzleBoard(new int[] { 0, 1, 2, 3,
				4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15 });
		FifteenPuzzleBoard newBoard = new FifteenPuzzleBoard(board);
		
		statesGenerated.add(new FifteenPuzzleBoard(board));
		int pasos = 1;
		while (pasos<=depth) {

			newBoard = new FifteenPuzzleBoard(board);
			int th = r.nextInt(4);
			if (th == 0) {
				newBoard.moveGapUp();
				if   (!statesGenerated.contains(newBoard)){
					 statesGenerated.add(new FifteenPuzzleBoard(newBoard));
					 board.moveGapUp();
					 pasos++;
				}
			}
			if (th == 1) {
				newBoard.moveGapDown();
				if   (!statesGenerated.contains(newBoard)){
					 statesGenerated.add(new FifteenPuzzleBoard(newBoard));
					 board.moveGapDown();
					 pasos++;
				}
			}
			if (th == 2) {
				newBoard.moveGapLeft();
				if   (!statesGenerated.contains(newBoard)){
					 statesGenerated.add(new FifteenPuzzleBoard(newBoard));
					 board.moveGapLeft();
					 pasos++;
				}			
			}
			if (th == 3) {
				newBoard.moveGapRight();
				if   (!statesGenerated.contains(newBoard)){
					 statesGenerated.add(new FifteenPuzzleBoard(newBoard));
					 board.moveGapRight();
					 pasos++;
				}				
			}
			
			
		}
		

		return(board);

	}
	
	//devuelve un estado aleatorio de profundidad depth desde 
	//initial State. Ojo, no hay garantia de que no haya una solucion mas corta.
	public static FifteenPuzzleBoard random(int depth, FifteenPuzzleBoard initialState){
		 Set<Object> statesGenerated = new HashSet<Object>();

		Random r = new Random();
		FifteenPuzzleBoard board = new FifteenPuzzleBoard(initialState);
		FifteenPuzzleBoard newBoard = new FifteenPuzzleBoard(board);
		
		statesGenerated.add(new FifteenPuzzleBoard(board));
		int pasos = 1;
		int limit = 100000; //OJO podria no encontrar solucion de esa profundidad. Ponemos un limite de iteraciones
		int cont = 1;
		while (pasos<=depth && cont < limit) {
			newBoard = new FifteenPuzzleBoard(board);
			int th = r.nextInt(4);
			if (th == 0) {
				newBoard.moveGapUp();
				if   (!statesGenerated.contains(newBoard)){
					 statesGenerated.add(new FifteenPuzzleBoard(newBoard));
					 board.moveGapUp();
					 pasos++;
				}
			}
			if (th == 1) {
				newBoard.moveGapDown();
				if   (!statesGenerated.contains(newBoard)){
					 statesGenerated.add(new FifteenPuzzleBoard(newBoard));
					 board.moveGapDown();
					 pasos++;
				}
			}
			if (th == 2) {
				newBoard.moveGapLeft();
				if   (!statesGenerated.contains(newBoard)){
					 statesGenerated.add(new FifteenPuzzleBoard(newBoard));
					 board.moveGapLeft();
					 pasos++;
				}			
			}
			if (th == 3) {
				newBoard.moveGapRight();
				if   (!statesGenerated.contains(newBoard)){
					 statesGenerated.add(new FifteenPuzzleBoard(newBoard));
					 board.moveGapRight();
					 pasos++;
				}				
			}
			
		cont++;	
		}	

		return(board);
	}

}