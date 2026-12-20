package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a061.A061150;

/**
 * A007441 1 + Sum_{n&gt;=1} a_n x^n = Product_{n&gt;=1} (1-x^n)^prime(n).
 * @author Sean A. Irvine
 */
public class A007441 extends CachedSequence {

  private final DirectSequence mSum = DirectSequence.create(new A061150());

  /** Construct the sequence. */
  public A007441() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(a(n - k).multiply(mSum.a(k)));
    }
    return sum.divide(n).negate();
  }
}
