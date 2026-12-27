package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts of octant walks with symmetric step sets in which every step increases the coordinate sum by one.
 * @author Gregory Morse
 */
public class SymmetricOctantWalks extends Sequence0 {
  private static final int[][] STANDARD = {
    {0, 0, 1}, {0, 1, 0}, {1, 0, 0}, {-1, 1, 1}, {1, -1, 1}, {1, 1, -1},
  };
  private static final int[][] EXTENDED = {
    {0, 0, 1}, {0, 1, 0}, {1, 0, 0}, {-1, 1, 1}, {1, -1, 1}, {1, 1, -1},
    {-2, 1, 2}, {-2, 2, 1}, {1, -2, 2}, {1, 2, -2}, {2, -2, 1}, {2, 1, -2},
    {-1, 0, 2}, {-1, 2, 0}, {0, -1, 2}, {0, 2, -1}, {2, -1, 0}, {2, 0, -1},
  };

  /** The walk endpoints contributing to the sequence. */
  protected enum Projection {
    AXIS, EDGE_MIDPOINT, FACE_SUM, FIXED_COORDINATE, BALANCED, EDGE, EDGE_BALANCED, TOTAL, MID_SLICE
  }

  private final int[][] mSteps;
  private final int mMaxStep;
  private final Projection mProjection;
  private final boolean mTriangle;
  private Z[][] mLayer = {{Z.ONE}};
  private int mLevel = 0;
  private int mN = -1;
  private int mK = -1;

  /**
   * Choose the step set and the projection.
   * @param extended include the steps of coordinate magnitude two
   * @param projection endpoints to count
   */
  protected SymmetricOctantWalks(final boolean extended, final Projection projection) {
    mSteps = extended ? EXTENDED : STANDARD;
    mMaxStep = extended ? 2 : 1;
    mProjection = projection;
    mTriangle = projection == Projection.FIXED_COORDINATE || projection == Projection.EDGE;
  }

  private Z count(final int x, final int y, final int z) {
    if (x < 0 || y < 0 || z < 0) {
      return Z.ZERO;
    }
    // All permutations of an endpoint have the same count.
    final int a = Math.min(x, Math.min(y, z));
    final int c = Math.max(x, Math.max(y, z));
    return mLayer[a][x + y + z - 2 * a - c];
  }

  private void advance() {
    final int level = mLevel + 1;
    final Z[][] next = new Z[level / 3 + 1][];
    for (int a = 0; a < next.length; ++a) {
      final Z[] row = new Z[(level - a) / 2 - a + 1];
      next[a] = row;
      for (int j = 0; j < row.length; ++j) {
        final int b = a + j;
        final int c = level - a - b;
        Z sum = Z.ZERO;
        for (final int[] step : mSteps) {
          sum = sum.add(count(a - step[0], b - step[1], c - step[2]));
        }
        row[j] = sum;
      }
      // Subsequent rows cannot reach this smallest coordinate in the previous layer.
      if (a >= mMaxStep) {
        mLayer[a - mMaxStep] = null;
      }
    }
    mLayer = next;
    mLevel = level;
  }

  private Z coordinateSum(final int x) {
    Z result = Z.ZERO;
    final int rest = mLevel - x;
    for (int y = 0; y < (rest + 1) / 2; ++y) {
      result = result.add(count(x, y, rest - y).multiply2());
    }
    if ((rest & 1) == 0) {
      result = result.add(count(x, rest / 2, rest / 2));
    }
    return result;
  }

  private Z total() {
    Z result = Z.ZERO;
    for (int a = 0; a < mLayer.length; ++a) {
      for (int j = 0; j < mLayer[a].length; ++j) {
        final int b = a + j;
        final int c = mLevel - a - b;
        final int orbit = a == c ? 1 : a == b || b == c ? 3 : 6;
        result = result.add(mLayer[a][j].multiply(orbit));
      }
    }
    return result;
  }

  @Override
  public Z next() {
    if (!mTriangle || ++mK > mN) {
      ++mN;
      mK = 0;
      final int level = mProjection == Projection.EDGE_MIDPOINT || mProjection == Projection.MID_SLICE
        ? Math.multiplyExact(mN, 2) : mN;
      while (mLevel < level) {
        advance();
      }
    }
    switch (mProjection) {
      case AXIS:
        return mLayer[0][0];
      case EDGE_MIDPOINT:
        return mLayer[0][mN];
      case EDGE_BALANCED:
        return mLayer[0][mLevel / 2];
      case TOTAL:
        return total();
      case MID_SLICE:
        return coordinateSum(mN);
      case FACE_SUM:
        return coordinateSum(0);
      case FIXED_COORDINATE:
        return coordinateSum(mK);
      case BALANCED:
        return count(mLevel / 3, (mLevel + 1) / 3, (mLevel + 2) / 3);
      default:
        return mLayer[0][Math.min(mK, mN - mK)];
    }
  }
}
