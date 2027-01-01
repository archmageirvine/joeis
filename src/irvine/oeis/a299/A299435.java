package irvine.oeis.a299;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A299435 G.f.: Sum_{n&gt;=0} binomial((n+1)^2, n)/(n+1) * x^n / (1 + x)^((n+1)^2).
 * @author Gregory Morse
 */
public class A299435 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      final long e = (k + 1L) * (k + 1);
      sum = Functions.BINOMIAL.z(e, k).multiply(Functions.BINOMIAL.z(e + mN - k - 1, mN - k)).divide(k + 1).subtract(sum);
    }
    return sum;
  }
}
