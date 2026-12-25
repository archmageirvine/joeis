package irvine.oeis.a201;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000009;
import irvine.oeis.a000.A000041;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A201376 Triangle read by rows: T(n,k) (0 &lt;= k &lt;= n) is the number of partitions of (n,k) into a sum of pairs.
 * @author Gregory Morse
 */
public class A201376 extends CompletedRowTriangle {

  private final boolean mDistinct;
  private final Sequence mAxis;
  private final List<int[]> mGcd = new ArrayList<>();
  private final List<Long> mDivisorWeights = new ArrayList<>();

  /** Construct the sequence. */
  public A201376() {
    this(false);
  }

  /**
   * Construct the triangle.
   * @param distinct whether the pairs must be distinct
   */
  protected A201376(final boolean distinct) {
    mDistinct = distinct;
    mAxis = distinct ? new A000009() : new A000041();
  }

  @Override
  protected Z[] computeRow(final int n) {
    final int[] gcd = new int[n + 1];
    long sigma = 0;
    for (int j = 0; j <= n; ++j) {
      gcd[j] = Functions.GCD.i(n, j);
      if (j > 0 && n % j == 0) {
        sigma += mDistinct && (j & 1) == 0 ? -(n / j) : n / j;
      }
    }
    mGcd.add(gcd);
    mDivisorWeights.add(sigma);
    final Z[] row = new Z[n + 1];
    row[0] = mAxis.next();
    // Compare coefficients after applying x*d/dx to the defining product.
    for (int k = 1; k <= n; ++k) {
      Z total = Z.ZERO;
      for (int i = 1; i <= n; ++i) {
        for (int j = 0; j <= k; ++j) {
          final int g = mGcd.get(Math.max(i, j))[Math.min(i, j)];
          final long weight = (i / g) * mDivisorWeights.get(g);
          if (weight != 0) {
            final int x = n - i;
            final int y = k - j;
            final Z value = y == n ? row[x] : get(Math.max(x, y), Math.min(x, y));
            total = total.add(value.multiply(weight));
          }
        }
      }
      row[k] = total.divide(n);
    }
    return row;
  }
}
