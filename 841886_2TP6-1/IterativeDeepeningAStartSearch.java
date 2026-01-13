package aima.core.search.informed;

import java.util.Collections;
import java.util.List;

import aima.core.agent.Action;
import aima.core.environment.eightpuzzle.ManhattanHeuristicFunction2;
import aima.core.search.framework.EvaluationFunction;
import aima.core.search.framework.GraphSearch;
import aima.core.search.framework.HeuristicFunction;
import aima.core.search.framework.Metrics;
import aima.core.search.framework.Node;
import aima.core.search.framework.NodeExpander;
import aima.core.search.framework.Problem;
import aima.core.search.framework.Search;
import aima.core.search.framework.SearchUtils;
import aima.core.search.informed.AStarSearch;
import aima.core.search.uninformed.DepthLimitedSearch;

public class IterativeDeepeningAStartSearch extends NodeExpander implements Search {
	public static final String PATH_COST = "pathCost";
	
	private EvaluationFunction ev;
	private double limit;
	
	// Not infinity, but will do, :-)
	private final int infinity = Integer.MAX_VALUE;

	private final Metrics iterationMetrics;

	public IterativeDeepeningAStartSearch(EvaluationFunction ev_) {
		iterationMetrics = new Metrics();
		iterationMetrics.set(METRIC_NODES_EXPANDED, 0);
		iterationMetrics.set(METRIC_NODES_GENERATED,0);
		iterationMetrics.set(PATH_COST, 0);
		ev=ev_;
	}   

	public List<Action> search(Problem p) throws Exception {
		iterationMetrics.set(METRIC_NODES_EXPANDED, 0);
		iterationMetrics.set(METRIC_NODES_GENERATED,0);
		iterationMetrics.set(PATH_COST, 0);
		
		Node node=new Node(p.getInitialState());
		limit=ev.f(node);
		
		// for depth = 0 to infinity do
		for (int i = 0; i <= infinity; i++) {

			DepthLimitedSearchA dlsA = new DepthLimitedSearchA(limit,ev);
			List<Action> result = dlsA.search(p);
			iterationMetrics.set(METRIC_NODES_EXPANDED,
					iterationMetrics.getInt(METRIC_NODES_EXPANDED)
							+ dlsA.getMetrics().getInt(METRIC_NODES_EXPANDED));
			iterationMetrics.set(METRIC_NODES_GENERATED,
					iterationMetrics.getInt(METRIC_NODES_GENERATED)
							+ dlsA.getMetrics().getInt(METRIC_NODES_GENERATED));
			// if result != cutoff then return result
			if (!dlsA.isCutOff(result)) {
				iterationMetrics.set(PATH_COST, dlsA.getPathCost());
				return result;
			}
			limit=dlsA.getMin();
		}
		return failure();
	}

	@Override
	public Metrics getMetrics() {
		return iterationMetrics;
	}

	//
	// PRIVATE METHODS
	//

	private List<Action> failure() {
		return Collections.emptyList();
	}
}