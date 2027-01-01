package irvine.oeis.a265;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A265277 E.g.f.: Sum_{n&gt;=0} (n*y + x^n)^n / n!  -  Sum_{n&gt;=0} n^n*y^n / n!  at y=2.
 * @author Gregory Morse
 */
public class A265277 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final int n = ++mN;
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int k = d.intValue();
      final int j = n / k;
      if (j <= k) {
        sum = sum.add(Functions.FACTORIAL.z(n).divide(Functions.FACTORIAL.z(k)).multiply(Functions.BINOMIAL.z(k, j)).multiply(d.multiply2().pow(k - j)));
      }
    }
    return sum;
  }
}
