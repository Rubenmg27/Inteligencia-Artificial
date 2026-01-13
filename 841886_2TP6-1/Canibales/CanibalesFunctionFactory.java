package aima.core.environment.Canibales;

import java.util.LinkedHashSet;
import java.util.Set;

import aima.core.agent.Action;
import aima.core.search.framework.ActionsFunction;
import aima.core.search.framework.ResultFunction;

/**
 * @author Ravi Mohan
 * @author Ciaran O'Reilly
 */
public class CanibalesFunctionFactory {
	private static ActionsFunction _actionsFunction = null;
	private static ResultFunction _resultFunction = null;

	public static ActionsFunction getActionsFunction() {
		if (null == _actionsFunction) {
			_actionsFunction = new EPActionsFunction();
		}
		return _actionsFunction;
	}

	public static ResultFunction getResultFunction() {
		if (null == _resultFunction) {
			_resultFunction = new EPResultFunction();
		}
		return _resultFunction;
	}

	private static class EPActionsFunction implements ActionsFunction {
		public Set<Action> actions(Object state) {
			CanibalesBoard board = (CanibalesBoard) state;

			Set<Action> actions = new LinkedHashSet<Action>();

			if (board.canMoveGap(CanibalesBoard.Move2C)) {
				actions.add(CanibalesBoard.Move2C);
			}
			if (board.canMoveGap(CanibalesBoard.Move1C)) {
				actions.add(CanibalesBoard.Move1C);
			}
			if (board.canMoveGap(CanibalesBoard.Move2M)) {
				actions.add(CanibalesBoard.Move2M);
			}
			if (board.canMoveGap(CanibalesBoard.Move1M)) {
				actions.add(CanibalesBoard.Move1M);
			}
			if (board.canMoveGap(CanibalesBoard.Move1M1C)) {
				actions.add(CanibalesBoard.Move1M1C);
			}

			return actions;
		}
	}

	private static class EPResultFunction implements ResultFunction {
		public Object result(Object s, Action a) {
			CanibalesBoard board = (CanibalesBoard) s;

			if (CanibalesBoard.Move2C.equals(a)
					&& board.canMoveGap(CanibalesBoard.Move2C)) {
				CanibalesBoard newBoard = new CanibalesBoard(board);
				newBoard.move2C();
				return newBoard;
			} else if (CanibalesBoard.Move1C.equals(a)
					&& board.canMoveGap(CanibalesBoard.Move1C)) {
				CanibalesBoard newBoard = new CanibalesBoard(board);
				newBoard.move1C();
				return newBoard;
			} else if (CanibalesBoard.Move2M.equals(a)
					&& board.canMoveGap(CanibalesBoard.Move2M)) {
				CanibalesBoard newBoard = new CanibalesBoard(board);
				newBoard.move2M();
				return newBoard;
			} else if (CanibalesBoard.Move1M.equals(a)
					&& board.canMoveGap(CanibalesBoard.Move1M)) {
				CanibalesBoard newBoard = new CanibalesBoard(board);
				newBoard.move1M();
				return newBoard;
			} else if (CanibalesBoard.Move1M1C.equals(a)
					&& board.canMoveGap(CanibalesBoard.Move1M1C)) {
				CanibalesBoard newBoard = new CanibalesBoard(board);
				newBoard.move1M1C();
				return newBoard;
			}

			// The Action is not understood or is a NoOp
			// the result will be the current state.
			return s;
		}
	}
}