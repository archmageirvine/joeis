package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A367198 T(n, k) = Sum_{m = 0..n-1} Stirling1(m+1, k)*binomial(n, m)*(-1)^(n + k), where "Stirling1" are the signed Stirling numbers of the first kind.
 * @author Gregory Morse
 */
public class A367198 extends Triangle {

  /** Construct the sequence. */
  public A367198() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int m = 0; m <= n; ++m) {
      sum = sum.add(Functions.STIRLING1.z(m + 1, k + 1).multiply(Functions.BINOMIAL.z(n + 1, m)));
    }
    return ((n + k) & 1) == 0 ? sum : sum.negate();
  }
}
