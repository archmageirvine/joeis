package irvine.oeis.triangle;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;

/**
 * Statistics of peakless Motzkin paths from powers of their generating function.
 * @author Gregory Morse
 */
public abstract class PeaklessMotzkinTriangle extends BoundedLambdaTable {

  /** Quantity counted in column k. */
  public enum Statistic {
    /** Combined length of the initial and final horizontal tails. */
    TAILS,
    /** Position of the first horizontal step. */
    FIRST,
    /** Horizontal steps at height k. */
    LEVEL,
    /** Up steps starting at height k. */
    UP
  }

  /**
   * Construct the triangle.
   * @param offset first row
   * @param statistic path statistic
   */
  protected PeaklessMotzkinTriangle(final int offset, final Statistic statistic) {
    super(offset, offset, 1, statistic == Statistic.FIRST ? 1 : 0,
      n -> statistic == Statistic.TAILS ? n : (n + 1) / 2 - (statistic == Statistic.FIRST ? 0 : statistic == Statistic.UP ? 2 : 1),
      new Coefficients(statistic)::term);
  }

  private static final class Coefficients extends MemoryFunctionInt2<Z> {
    private final Statistic mStatistic;

    private Coefficients(final Statistic statistic) {
      mStatistic = statistic;
    }

    @Override
    protected Z compute(final int n, final int k) {
      if (n <= 0 || k == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      // G = 1 + xG + x^2 G(G-1).
      return get(n, k - 1).add(get(n - 1, k)).add(get(n - 2, k + 1)).subtract(get(n - 2, k));
    }

    private Z term(final int n, final int k) {
      switch (mStatistic) {
        case TAILS:
          final int r = n - k;
          return r == 0 ? Z.ONE : r == 1 ? Z.ZERO : get(r, 1).subtract(get(r - 1, 1).multiply2()).add(get(r - 2, 1)).multiply(k + 1);
        case FIRST:
          return get(n - 2 * k + 1, k);
        case LEVEL:
          return get(n - 2 * k - 1, 2 * k + 2);
        case UP:
          return get(n - 2 * k - 2, 2 * k + 3).subtract(get(n - 2 * k - 2, 2 * k + 2));
        default:
          throw new IllegalStateException();
      }
    }
  }
}
