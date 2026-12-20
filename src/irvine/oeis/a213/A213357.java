package irvine.oeis.a213;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A213357 E.g.f. satisfies A(x) = 1 + (exp(x) - 1) * A(exp(x) - 1).
 * @author Sean A. Irvine
 */
public class A213357 extends CachedSequence {

  /** Construct the sequence. */
  public A213357() {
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
      sum = sum.add(a(k - 1).multiply(k).multiply(Functions.STIRLING2.z(n, k)));
    }
    return sum;
  }
}
