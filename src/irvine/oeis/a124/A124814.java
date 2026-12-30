package irvine.oeis.a124;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A124814 Triangle of number of 4-ary Lyndon words of length n containing exactly k 1s.
 * @author Gregory Morse
 */
public class A124814 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z dd : Jaguar.factor(Functions.GCD.i(n, k)).divisors()) {
      final int d = dd.intValueExact();
      sum = sum.add(Binomial.binomial(n / d, k / d).multiply(Z.THREE.pow((n - k) / d)).multiply(Functions.MOBIUS.i(d)));
    }
    return sum.divide(n);
  }
}
