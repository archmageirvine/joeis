package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A292830 a(1) = 1, for n&gt;=2, a(n) = B(2*n-1, n), where B(n, x) is the Bernoulli polynomial.
 * @author Gregory Morse
 */
public class A292830 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int j = 1; j < mN; ++j) {
      total = total.add(Z.valueOf(j).pow(2L * mN - 2));
    }
    return total.multiply(2L * mN - 1);
  }
}
