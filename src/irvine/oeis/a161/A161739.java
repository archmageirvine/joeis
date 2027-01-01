package irvine.oeis.a161;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a008.A008955;
import irvine.oeis.triangle.Triangle;

/**
 * A161739 The RSEG2 triangle.
 * @author Gregory Morse
 */
public class A161739 extends Triangle {

  private final A008955 mT = new A008955();

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int j = k; j <= n; ++j) {
      final Z term = Functions.STIRLING2.z(n, j).multiply(mT.get(j - 1, j - k)).multiply(Functions.FACTORIAL.z(n).divide(Functions.FACTORIAL.z(j)));
      sum = ((j - k) & 1) == 0 ? sum.add(term) : sum.subtract(term);
    }
    return sum;
  }
}
