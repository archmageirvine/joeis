package irvine.oeis.a369;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A369424 Expansion of Sum_{n&gt;=1} x^(n^2)*((1+x)/(1-x))^n.
 * @author Gregory Morse
 */
public class A369424 extends Sequence1 {

  private final boolean mTriangular;
  private final List<Z[]> mPowers = new ArrayList<>();
  private int mN = 0;

  /** Construct the sequence. */
  public A369424() {
    this(false);
  }

  /**
   * Construct the series.
   * @param triangular true for triangular shifts, false for square shifts
   */
  protected A369424(final boolean triangular) {
    mTriangular = triangular;
  }

  @Override
  public Z next() {
    final int n = ++mN;
    Z sum = Z.ZERO;
    for (int k = 1; ; ++k) {
      final long shift = mTriangular ? (long) k * (k + 1) / 2 : (long) k * k;
      if (shift > n) {
        return sum;
      }
      final int j = n - (int) shift;
      final Z term;
      if (j == 0) {
        term = Z.ONE;
        mPowers.add(new Z[] {Z.ZERO, Z.ONE});
      } else {
        // For C=((1+x)/(1-x))^k, use (1-x^2)*C' = 2*k*C.
        final Z[] row = mPowers.get(k - 1);
        term = row[1].multiply(2L * k).add(row[0].multiply(j - 2)).divide(j);
        row[0] = row[1];
        row[1] = term;
      }
      sum = sum.add(term);
    }
  }
}
