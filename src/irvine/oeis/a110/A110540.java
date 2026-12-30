package irvine.oeis.a110;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A110540 Invertible triangle: T(n,k) = number of k-ary Lyndon words of length n-k+1 with trace 1 modulo k.
 * @author Gregory Morse
 */
public class A110540 extends Triangle {

  /** Construct the sequence. */
  public A110540() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    final int m = n - k + 1;
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(m).divisors()) {
      if (Functions.GCD.i(d.intValueExact(), k + 1) == 1) {
        sum = sum.add(Z.valueOf(k + 1).pow(m / d.intValueExact() - 1).multiply(Functions.MOBIUS.i(d)));
      }
    }
    return sum.divide(m);
  }
}
