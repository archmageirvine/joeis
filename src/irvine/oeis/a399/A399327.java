package irvine.oeis.a399;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A399327 Triangle read by rows: T(n, k) = Sum_{i=1..n-k+1} binomial(n, i) * binomial(n, i-1) * T(n-i, k-1) * Sum_{j=0..i-1} T(i-1, j) for k &gt; 0, T(n, 0) = 0^n.
 * @author Gregory Morse
 */
public class A399327 extends Triangle {

  /** Construct the sequence. */
  public A399327() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int i = 1; i <= n - k + 1; ++i) {
      Z row = Z.ZERO;
      for (int j = 0; j < i; ++j) {
        row = row.add(get(i - 1, j));
      }
      sum = sum.add(Functions.BINOMIAL.z(n, i).multiply(Functions.BINOMIAL.z(n, i - 1)).multiply(get(n - i, k - 1)).multiply(row));
    }
    return sum;
  }
}
