package irvine.oeis.a196;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A196354 E.g.f.: 1 + Sum_{n&gt;=1} 2*cosh(n*x) * x^(n^2).
 * @author Gregory Morse
 */
public class A196354 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN / k; ++k) {
      final int d = mN - k * k;
      if ((d & 1) == 0) {
        sum = sum.add(Z.valueOf(k).pow(d).multiply(Functions.FACTORIAL.z(mN)).divide(Functions.FACTORIAL.z(d)));
      }
    }
    return sum.multiply2();
  }
}
