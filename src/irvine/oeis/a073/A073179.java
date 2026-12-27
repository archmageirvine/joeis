package irvine.oeis.a073;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A073179 a(n) = n!^2 times coefficient of x^n in Sum_{k&gt;=0} x^k/k!^2/4^k*((2-x)/(1-x))^(2*k).
 * @author Sean A. Irvine
 */
public class A073179 extends Sequence0 {

  private int mN = -1;

  // If f = ((2-x)/(1-x))^(2*k), then (2-3*x+x^2)*f' = 2*k*f.
  private Z coeff(final int k, final int n) {
    Z prev = Z.ZERO;
    Z c = Z.ONE.shiftLeft(2L * k);
    for (int j = 0; j < n; ++j) {
      final Z next = c.multiply(2L * k + 3L * j).subtract(prev.multiply(j - 1)).divide(2L * (j + 1));
      prev = c;
      c = next;
    }
    return c;
  }

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    Z scale = Z.ONE;
    for (int k = ++mN; k >= 0; --k) {
      sum = sum.add(coeff(k, mN - k).multiply(scale));
      scale = scale.multiply(4L * k * k);
    }
    return sum.shiftRight(2L * mN);
  }
}
