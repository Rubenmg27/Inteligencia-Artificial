package aima.core.environment.fifteenpuzzle;

import aima.core.environment.eightpuzzle.EightPuzzleBoard;
import aima.core.environment.eightpuzzle.EightPuzzleGoalTest2;
import aima.core.search.framework.HeuristicFunction;
import aima.core.util.datastructure.XYLocation;

/**
 * @author Ravi Mohan
 * 
 */
public class ManhattanHeuristicFunctionFifteenPuzzle implements HeuristicFunction {

	public double h(Object state) {
		FifteenPuzzleBoard board = (FifteenPuzzleBoard) state;
		FifteenPuzzleBoard goalboard=FifteenPuzzleGoalTest.goal;
		int retVal = 0;
		for (int i = 1; i < 16; i++) {
			XYLocation loc = board.getLocationOf(i);
			XYLocation locgoal = goalboard.getLocationOf(i);
			retVal += evaluateManhattanDistanceOf(loc, locgoal);
		}
		return retVal;
	}

	public int evaluateManhattanDistanceOf(XYLocation loc, XYLocation locgoal) {
		int retVal = -1;
		int xpos = loc.getXCoOrdinate();
		int ypos = loc.getYCoOrdinate();
		int xposgoal = locgoal.getXCoOrdinate();
		int yposgoal = locgoal.getYCoOrdinate();
		retVal = Math.abs(xpos - xposgoal) + Math.abs(ypos - yposgoal);
		return retVal;
	}
}