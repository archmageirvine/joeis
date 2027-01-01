package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A122610 Triangle read by rows: T(n,k) is coefficient of x^k in Sum_{m=0..n} x^m*(1-x)^(n-m)*(-1)^[(m+1)/2]*binomial(m-[(m+1)/2],[m/2]).
 * @author Gregory Morse
 */
public class A122610 extends Triangle {

  /** Construct the sequence. */
  public A122610() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    // The OEIS programs use n in the upper binomial index.
    Z sum = Z.ZERO;
    for (int m = 0; m <= k; ++m) {
      sum = sum.add(Functions.BINOMIAL.z(n - m, k - m).multiply(Functions.BINOMIAL.z(n - (m + 1) / 2, m / 2)).multiply(((k - m / 2) & 1) == 0 ? 1 : -1));
    }
    return sum;
  }
}
