package irvine.oeis.a323;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A323207 a(n) = Sum_{k=0..n} hypergeometric([-k, k + 1], [-k - 1], n - k).
 * @author Gregory Morse
 */
public class A323207 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      Z term = Z.ZERO;
      for (int j = k; j >= 0; --j) {
        term = term.multiply(mN - k).add(Functions.BINOMIAL.z(k + j, j).multiply(k + 1 - j).divide(k + 1));
      }
      sum = sum.add(term);
    }
    return sum;
  }
}
