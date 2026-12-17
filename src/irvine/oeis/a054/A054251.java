package irvine.oeis.a054;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A054251 a(0) = 1; a(n) = Sum_{0 &lt;= k &lt; n and gcd(k, n) != 1} a(k).
 * @author Sean A. Irvine
 */
public class A054251 extends CachedSequence {

  /** Construct the sequence. */
  public A054251() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      if (Functions.GCD.i(k, n) != 1) {
        sum = sum.add(a(k));
      }
    }
    return sum;
  }
}
