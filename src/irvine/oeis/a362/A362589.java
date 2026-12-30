package irvine.oeis.a362;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A362589 Triangular array read by rows.  T(n,k) is the number of ways to form an ordered pair of n-permutations and then choose a size k subset of its common descent set, n &gt;= 0, 0 &lt;= k &lt;= max{0,n-1}.
 * @author Gregory Morse
 */
public class A362589 extends BaseTriangle {

  /** Construct the sequence. */
  public A362589() {
    super(0, 0, 0, n -> Math.max(1, n));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // The first block of j letters forces j - 1 marked descents in both permutations.
    Z sum = Z.ZERO;
    for (int j = 1; j <= k + 1; ++j) {
      if (n == j || k + 1 < n) {
        sum = sum.add(Binomial.binomial(n, j).square().multiply(get(n - j, k - j + 1)));
      }
    }
    return sum;
  }
}
