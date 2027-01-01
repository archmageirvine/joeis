package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A261686 Values of |F-hat_4(n)|, a sum involving Stirling numbers of the second kind.
 * @author Gregory Morse
 */
public class A261686 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= n - 4; ++k) {
      sum = sum.signedAdd((k & 1) == 0, Binomial.binomial(2L * n - 4, n + k).multiply(Functions.STIRLING2.z(n + k, k)));
    }
    return sum.abs();
  }
}
