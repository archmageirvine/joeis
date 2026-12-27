package irvine.oeis.a054;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A054653 Number of acyclic orientations of the Hamming graph (K_3) x (K_n).
 * @author Gregory Morse
 */
public class A054653 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    // Cancel factorial ratios before evaluating the chromatic polynomial at -1.
    final Z f = Functions.FACTORIAL.z(++mN);
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      Z inner = Z.ZERO;
      for (int c = 0; c <= k; ++c) {
        inner = inner.add(Binomial.binomial(3L * k, k - c).shiftLeft(c).multiply(f.divide(Functions.FACTORIAL.z(c))));
      }
      sum = sum.add(inner.multiply(f.divide(Functions.FACTORIAL.z(k)).square()).multiply(f.divide(Functions.FACTORIAL.z(mN - k))));
    }
    return sum;
  }
}
