package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A341407 INVERT transform of pi (A000720).
 * @author Georg Fischer
 */
public class A341407 extends CachedSequence {

  /** Construct the sequence. */
  public A341407() {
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
      sum = sum.add(a(n - k).multiply(Functions.PRIME_PI.l(k)));
    }
    return sum;
  }
}
