package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A007464 Shifts left under GCD-convolution with itself.
 * @author Sean A. Irvine
 */
public class A007464 extends CachedSequence {

  /** Construct the sequence. */
  public A007464() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n < 2) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(a(k).gcd(a(n - k - 1)));
    }
    return sum;
  }
}
