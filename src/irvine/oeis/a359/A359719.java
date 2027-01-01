package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A359719 a(n) = coefficient of x^n/n! in A(x) = Sum_{n=-oo..+oo} x^(n*(3*n+1)/2) * (exp(3*n*x) - exp(-(3*n+1)*x)).
 * @author Gregory Morse
 */
public class A359719 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = -mN; k <= mN; ++k) {
      final long d = mN - k * (3L * k + 1) / 2;
      if (d >= 0) {
        final Z diff = Z.valueOf(3L * k).pow(d).subtract(Z.valueOf(-3L * k - 1).pow(d));
        sum = sum.add(diff.multiply(Functions.FACTORIAL.z(mN).divide(Functions.FACTORIAL.z(d))));
      }
    }
    return sum;
  }
}
