package irvine.oeis;

import irvine.math.z.Z;

/**
 * Lattice paths from the origin to (n,n), with fixed steps and optional diagonal bound.
 * @author Gregory Morse
 */
public class FixedStepDiagonalWalk extends AbstractSequence {
  private final boolean mBounded;
  private final int[][] mSteps;
  private final Z[][] mCounts;
  private final Z[][] mNodes;
  private int mLayer = -1;

  /**
   * Construct the sequence.
   * @param bounded restrict to 0 &lt;= y &lt;= x
   * @param nodes sum the number of nodes rather than count paths
   * @param steps coordinate changes (dx, dy)
   */
  protected FixedStepDiagonalWalk(final boolean bounded, final boolean nodes, final int[]... steps) {
    super(0);
    mBounded = bounded;
    mSteps = new int[steps.length][];
    int depth = 1;
    for (int k = 0; k < steps.length; ++k) {
      final int dx = steps[k][0];
      final int dy = steps[k][1];
      final int advance = bounded ? dx : Math.addExact(dx, dy);
      if (dx < 0 || (!bounded && dy < 0) || advance < 0 || (advance == 0 && dy <= 0)) {
        throw new IllegalArgumentException("Step does not advance in the layer ordering");
      }
      mSteps[k] = new int[] {advance, dy};
      depth = Math.max(depth, Math.addExact(advance, 1));
    }
    mCounts = new Z[depth][];
    mNodes = nodes ? new Z[depth][] : null;
  }

  private Z[] layer(final Z[][] history, final int n) {
    return history[n % history.length];
  }

  private void advance() {
    // Use x as the layer index under the diagonal bound, and x+y otherwise.
    final int n = ++mLayer;
    final Z[] counts = new Z[n + 1];
    final Z[] nodes = mNodes == null ? null : new Z[n + 1];
    mCounts[n % mCounts.length] = counts;
    if (nodes != null) {
      mNodes[n % mNodes.length] = nodes;
    }
    for (int y = 0; y <= n; ++y) {
      Z count = n == 0 ? Z.ONE : Z.ZERO;
      Z nodeCount = count;
      for (final int[] step : mSteps) {
        final int source = n - step[0];
        final int j = y - step[1];
        if (j >= 0 && j <= source) {
          final Z paths = layer(mCounts, source)[j];
          count = count.add(paths);
          if (nodes != null) {
            nodeCount = nodeCount.add(layer(mNodes, source)[j]).add(paths);
          }
        }
      }
      counts[y] = count;
      if (nodes != null) {
        nodes[y] = nodeCount;
      }
    }
  }

  @Override
  public Z next() {
    if (!mBounded && mLayer >= 0) {
      advance();
    }
    advance();
    return layer(mNodes == null ? mCounts : mNodes, mLayer)[mBounded ? mLayer : mLayer / 2];
  }
}
