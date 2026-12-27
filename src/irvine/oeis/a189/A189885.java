package irvine.oeis.a189;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A189885 T(n,k) = number of 1:4:sqrt(17) proportioned triangles on a (n+1) X (k+1) grid.
 * @author Gregory Morse
 */
public class A189885 extends LambdaArray {

  protected A189885(final int shortLeg, final int longLeg) {
    super(1, 1, 1, 1, (n, k) -> count(n, k, shortLeg, longLeg));
  }

  /** Construct the sequence. */
  public A189885() {
    this(1, 4);
  }

  static Z count(final int n, final int k, final int shortLeg, final int longLeg) {
    // Count translations of the two reflected bounding boxes for each long leg.
    Z sum = Z.ZERO;
    for (long i = 0; i <= n / longLeg; ++i) {
      for (long j = i == 0 ? 1 : 0; j <= k / longLeg; ++j) {
        final long x = longLeg * i;
        final long y = longLeg * j;
        final long u = shortLeg * j;
        final long v = shortLeg * i;
        final long a = Math.max(0, n + 1L - Math.max(x, u)) * Math.max(0, k + 1L - y - v);
        final long b = Math.max(0, k + 1L - Math.max(y, v)) * Math.max(0, n + 1L - x - u);
        sum = sum.add(Z.valueOf(a + b).multiply(i == 0 || j == 0 ? 2 : 4));
      }
    }
    return shortLeg == longLeg ? sum.divide2() : sum;
  }
}
