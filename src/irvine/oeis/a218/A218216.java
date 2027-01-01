package irvine.oeis.a218;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A218216 G.f.: Sum_{n&gt;=0} x^n * Sum_{k=0..n} binomial(n,k)^4 * x^k*(1-x)^(n-k).
 * @author Gregory Morse
 */
public class A218216 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int j = (mN + 1) / 2; j <= mN; ++j) {
      final int k = mN - j;
      Z inner = Z.ZERO;
      for (int i = 0; i <= k; ++i) {
        inner = Functions.BINOMIAL.z(j, i).pow(4).multiply(Functions.BINOMIAL.z(j - i, k - i)).subtract(inner);
      }
      sum = sum.add(inner);
    }
    return sum;
  }
}
