package irvine.oeis.a220;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A220233 Triangular array read by rows.  T(n,k) is the number of labeled rooted trees of height at most 2 with exactly k leaves at a distance 1 from the root, n&gt;=1, 0&lt;=k&lt;=n-1.
 * @author Gregory Morse
 */
public class A220233 extends BaseTriangle {
  /** Construct the sequence. */
  public A220233() {
    super(1, 1, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n == 1) {
      return Z.ZERO; // The singleton occurs at k=1, outside the printed row.
    }
    final int m = n - 1 - k;
    Z total = Z.ZERO;
    for (int j = 0; j <= m / 2; ++j) {
      total = total.add(Binomial.binomial(m, j).multiply(Functions.FACTORIAL.z(j)).multiply(Functions.STIRLING2.z(m - j, j)));
    }
    return total.multiply(Binomial.binomial(n - 1, k)).multiply(n);
  }
}
