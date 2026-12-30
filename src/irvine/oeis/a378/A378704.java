package irvine.oeis.a378;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A378704 Array read by ascending antidiagonals: A(n, k) is the total area of n-Fibonacci polyominoes with k columns, where k &gt; 0.
 * @author Gregory Morse
 */
public class A378704 extends LambdaTable {

  protected enum Statistic {
    AREA, SEMIPERIMETER, INTERIOR
  }

  // A block of j columns has heights n, n-1, ..., n-j+1.
  static long area(final int n, final int j) {
    return j * (2L * n - j + 1) / 2;
  }

  private static final class Totals extends MemoryFunctionInt2<Z> {
    private final Statistic mStatistic;
    private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (k == 0) {
          return Z.ONE;
        }
        Z sum = Z.ZERO;
        for (int j = 1; j <= Math.min(k, n); ++j) {
          sum = sum.add(get(n, k - j));
        }
        return sum;
      }
    };

    private Totals(final Statistic statistic) {
      mStatistic = statistic;
    }

    @Override
    protected Z compute(final int n, final int k) {
      Z sum = Z.ZERO;
      for (int j = 1; j <= Math.min(k, n); ++j) {
        // A nonfinal block contributes j columns and a rise of j-1.
        final long semi = j == k ? (long) n + j : 2L * j - 1;
        final long value;
        switch (mStatistic) {
          case AREA:
            value = area(n, j);
            break;
          case SEMIPERIMETER:
            value = semi;
            break;
          default:
            value = area(n, j) - semi + (j == k ? 1 : 0);
        }
        sum = sum.add(get(n, k - j)).add(mCounts.get(n, k - j).multiply(value));
      }
      return sum;
    }
  }

  protected A378704(final Statistic statistic) {
    super(2, 2, n -> new Integer[] {1, n - 1}, null);
    final Totals totals = new Totals(statistic);
    mLambda = (n, k) -> totals.get(n - k + 1, k);
  }

  /** Construct the sequence. */
  public A378704() {
    this(Statistic.AREA);
  }
}
