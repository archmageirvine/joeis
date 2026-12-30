package irvine.oeis.a184;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000255;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A184182 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} whose longest block is of length k (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A184182 extends BaseTriangle {

  private final DirectSequence mOrders = DirectSequence.create(0, new A000255());

  private Z atMost(final int n, final int k) {
    if (k <= 0) {
      return Z.ZERO;
    }
    Z sum = Z.ZERO;
    // Inclusion-exclusion for m positive block lengths bounded by k.
    for (int m = (n - 1) / k + 1; m <= n; ++m) {
      Z count = Z.ZERO;
      for (int j = 0; j <= (n - m) / k; ++j) {
        final Z term = Binomial.binomial(m, j).multiply(Binomial.binomial(n - k * j - 1, m - 1));
        count = (j & 1) == 0 ? count.add(term) : count.subtract(term);
      }
      sum = sum.add(count.multiply(mOrders.a(m - 1)));
    }
    return sum;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return n == 0 ? Z.ONE : atMost(n, k).subtract(atMost(n, k - 1));
  }
}
