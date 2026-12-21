package irvine.oeis.a326;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A326477 Coefficients of polynomials related to ordered set partitions. Triangle read by rows, T_{m}(n, k) for m = 2 and 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A326477 extends Triangle {

  private final int mM;

  A326477(final int m) {
    mM = m;
  }

  /** Construct the sequence. */
  public A326477() {
    this(2);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // For E = sum z^(mj)/(mj)!, the row polynomials have e.g.f. F = (2-E)^(-x).
    // Compare coefficients in (2-E) F' = x E' F.
    Z sum = Z.ZERO;
    for (int j = Math.max(0, k - 1); j < n; ++j) {
      sum = sum.add(Binomial.binomial(mM * n, mM * j).multiply(get(j, k - 1).multiply(n - j).add(get(j, k).multiply(j))));
    }
    return sum.divide(n);
  }
}
