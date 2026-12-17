package irvine.oeis.a049;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A049299 a(n) = Product_{k = 0..n-1} (a(k) + a(n-1-k)), with a(0) = 1.
 * @author Sean A. Irvine
 */
public class A049299 extends CachedSequence {

  /** Construct the sequence. */
  public A049299() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z prod = Z.ONE;
    for (int k = 0; k < n; ++k) {
      prod = prod.multiply(a(k).add(a(n - 1 - k)));
    }
    return prod;
  }
}
