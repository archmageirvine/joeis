package irvine.oeis.triangle;

import java.util.function.Function;

import irvine.math.z.Z;

/**
 * Distribution of a local step statistic on paths from (0,0) to (n,n).
 * @author Gregory Morse
 */
public class DelannoyPathStatisticTriangle extends BaseTriangle {

  private static final int E = 0;
  private static final int N = 1;
  private static final int D = 2;

  /** Statistic to count. */
  protected enum Statistic {
    /** Two east steps crossing the diagonal. */
    EAST_CROSSING,
    /** Two east or two north steps crossing the diagonal. */
    CROSSING,
    /** Diagonal steps on the diagonal or its immediate neighbors. */
    NEAR_DIAGONAL,
    /** East followed by diagonal. */
    EAST_DIAGONAL,
    /** Diagonal not preceded by east. */
    OTHER_DIAGONAL
  }

  private final Statistic mStatistic;
  private int mN = -1;
  private Z[] mDistribution;

  /**
   * Construct the distribution in row order.
   * @param statistic statistic to count
   * @param size row length function
   */
  protected DelannoyPathStatisticTriangle(final Statistic statistic, final Function<Integer, Integer> size) {
    super(0, 0, 0, size);
    mStatistic = statistic;
  }

  private boolean counts(final int last, final int step, final int difference) {
    switch (mStatistic) {
      case EAST_CROSSING:
        return last == E && step == E && difference == 1;
      case CROSSING:
        return last == E && step == E && difference == 1 || last == N && step == N && difference == -1;
      case NEAR_DIAGONAL:
        return step == D && Math.abs(difference) <= 1;
      case EAST_DIAGONAL:
        return step == D && last == E;
      default:
        return step == D && last != E;
    }
  }

  private void append(final Z[] src, final Z[] dst, final int width, final int step, final int difference) {
    for (int last = 0; last <= D; ++last) {
      final int shift = counts(last, step, difference) ? 1 : 0;
      for (int k = 0; k < width - shift; ++k) {
        final Z value = src[last * width + k];
        if (value != null) {
          final int i = step * width + k + shift;
          dst[i] = dst[i] == null ? value : dst[i].add(value);
        }
      }
    }
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (mN != n) {
      final int width = mSizeFct.apply(n);
      Z[][] prev = null;
      for (int x = 0; x <= n; ++x) {
        final Z[][] curr = new Z[n + 1][3 * width];
        for (int y = 0; y <= n; ++y) {
          if (x == 0 && y == 0) {
            curr[0][D * width] = Z.ONE;
          }
          if (x > 0) {
            append(prev[y], curr[y], width, E, x - y);
          }
          if (y > 0) {
            append(curr[y - 1], curr[y], width, N, x - y);
          }
          if (x > 0 && y > 0) {
            append(prev[y - 1], curr[y], width, D, x - y);
          }
        }
        prev = curr;
      }
      mDistribution = prev[n];
      mN = n;
    }
    final int width = mSizeFct.apply(n);
    Z result = Z.ZERO;
    for (int last = 0; last <= D; ++last) {
      final Z value = mDistribution[last * width + k];
      if (value != null) {
        result = result.add(value);
      }
    }
    return result;
  }
}
