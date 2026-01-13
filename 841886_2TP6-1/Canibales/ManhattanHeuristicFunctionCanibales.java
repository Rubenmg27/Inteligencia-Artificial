package aima.core.environment.Canibales;

import aima.core.search.framework.HeuristicFunction;


/**
 * @author Ravi Mohan
 * 
 */
public class ManhattanHeuristicFunctionCanibales implements HeuristicFunction {

	public double h(Object state) {
		CanibalesBoard board = (CanibalesBoard) state;
		int retVal = 0;
		retVal +=evaluateManhattanDistanceOf(board.getCanIzq(),board.getMisIzq());
		return retVal;
	}

	public int evaluateManhattanDistanceOf(int Canizq, int Misizq) {
		int retVal = -1;
		retVal=(Canizq+Misizq)/2;

		return retVal;
	}
}