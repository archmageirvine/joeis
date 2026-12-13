package irvine.oeis;

import irvine.util.Pair;

/**
 * The bidirectional square-lattice curve U of A334188.
 * @author Gregory Morse
 */
public final class UCurve {

  private static final int E = 0;
  private static final int N = 1;
  private static final int W = 2;
  private static final int S = 3;
  private static final int NONE = -1;
  private static final int[] DX = {1, 0, -1, 0};
  private static final int[] DY = {0, 1, 0, -1};
  private static final int[] FORWARD_SQUARE = {E, N, S, W};
  private static final int[] BACKWARD_SQUARE = {N, W, E, S};
  // Rows are relative x = -2..1 and columns are relative y = -2..0.
  private static final int[][] FORWARD_JUNCTION = {
    {NONE, NONE, S}, {E, N, NONE}, {NONE, W, S}, {NONE, N, NONE}
  };
  private static final int[][] BACKWARD_JUNCTION = {
    {NONE, N, NONE}, {NONE, E, S}, {W, N, NONE}, {NONE, NONE, S}
  };

  private final boolean mBackward;
  private Pair<Long, Long> mPoint = new Pair<>(0L, 0L);

  /**
   * Construct a traversal in the chosen direction.
   */
  public UCurve(final boolean backward) {
    mBackward = backward;
  }

  /**
   * Return the curve coordinates.
   */
  public Pair<Long, Long> point() {
    return mPoint;
  }

  private int direction(final long x, final long y) {
    // At shared corners use the largest joining square before the local 2 X 2 rule.
    final int[][] junction = mBackward ? BACKWARD_JUNCTION : FORWARD_JUNCTION;
    for (long center = Long.highestOneBit(Math.max(x, y)) << 1; center >= 2; center >>>= 1) {
      final long mask = (center << 1) - 1;
      final long u = (x & mask) - center;
      final long v = (y & mask) - center;
      if (u >= -2 && u <= 1 && v >= -2 && v <= 0) {
        final int d = junction[(int) u + 2][(int) v + 2];
        if (d != NONE) {
          return d;
        }
      }
    }
    return (mBackward ? BACKWARD_SQUARE : FORWARD_SQUARE)[(int) ((x & 1) + 2 * (y & 1))];
  }

  /**
   * Advance the traversal and return the new coordinates.
   */
  public Pair<Long, Long> move() {
    final long x = mPoint.left();
    final long y = mPoint.right();
    final int d = direction(x, y);
    mPoint = new Pair<>(x + DX[d], y + DY[d]);
    return mPoint;
  }
}
