/**
 * This is where you implement the alpha-beta algorithm.
 * See <code>OthelloAlgorithm</code> for details
 *
 * @author Henrik Bj&ouml;rklund
 *
 */
public class AlphaBeta implements OthelloAlgorithm {
	protected int searchDepth;
	protected static final int DefaultDepth = 7;
	protected OthelloEvaluator evaluator;

	public AlphaBeta() {
		evaluator = new CountingEvaluator();
		searchDepth = DefaultDepth;
	}

	public AlphaBeta(OthelloEvaluator eval) {
		evaluator = eval;
		searchDepth = DefaultDepth;
	}

	public AlphaBeta(OthelloEvaluator eval, int depth) {
		evaluator = eval;
		searchDepth = depth;
	}

	public void setEvaluator(OthelloEvaluator eval) {
		evaluator = eval;
	}

	public void setSearchDepth(int depth) {
		searchDepth = depth;
	}

	@Override
	public OthelloAction evaluate(OthelloPosition pos) {
		// TODO: implement the alpha-beta algorithm
		Double alpha = Double.NEGATIVE_INFINITY;
		Double beta = Double.POSITIVE_INFINITY;
		OthelloAction bestAction = null;
		Double bestValue = Double.NEGATIVE_INFINITY;

		for (OthelloAction move : pos.getMoves()) {
			try {
				OthelloPosition child = pos.makeMove(move);
				Double value = Alpha_Beta(child, searchDepth-1, alpha, beta, false);
				if (value > bestValue) {
					bestValue = value;
					bestAction = move;
				}
				alpha = Math.max(alpha, bestValue);
			} catch (IllegalMoveException e) {
				// Handle illegal move, skip this move
				continue;
			}
		}
		return bestAction;

	}

	public Double Alpha_Beta(OthelloPosition pos, int depth, Double alpha, Double beta, boolean maximizingPlayer) {
		if (pos.getMoves().isEmpty() || depth == 0) {
			return Double.valueOf(evaluator.evaluate(pos));
		}
		if (maximizingPlayer)
			return maxValue(pos, depth, alpha, beta);
		else
			return minValue(pos, depth, alpha, beta);
	}

	private Double maxValue(OthelloPosition pos, int depth, Double alpha, Double beta) {
		Double value = Double.NEGATIVE_INFINITY;
		for (OthelloAction move : pos.getMoves()) {
			try {
				OthelloPosition child = pos.makeMove(move);
				value = Math.max(value, Alpha_Beta(child, depth - 1, alpha, beta, false));
				if (value >= beta) {
					return value; // Beta cut-off
				}
				alpha = Math.max(alpha, value);
			} catch (IllegalMoveException e) {
				// Handle illegal move, skip this move
				continue;
			}
		}
		return value;
	}

	private Double minValue(OthelloPosition pos, int depth, Double alpha, Double beta) {
		Double value = Double.POSITIVE_INFINITY;
		for (OthelloAction move : pos.getMoves()) {
			try {
				OthelloPosition child = pos.makeMove(move);
				value = Math.min(value, Alpha_Beta(child, depth - 1, alpha, beta, true));
				if (value <= alpha) {
					return value; // Alpha cut-off
				}
				beta = Math.min(beta, value);
			} catch (IllegalMoveException e) {
				// Handle illegal move, skip this move
				continue;
			}
		}
		return value;
	}

}