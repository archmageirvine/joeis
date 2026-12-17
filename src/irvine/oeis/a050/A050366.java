package irvine.oeis.a050;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A050366 Number of ways to write n as an lterm, where an lterm is an unordered sum which is either 2, or 1 + an ordered product of lterms.
 * @author Sean A. Irvine
 */
public class A050366 extends CachedSequence {

  private int mNext = 2;

  /** Construct the sequence. */
  public A050366() {
    super(2);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    // Fill the prefix iteratively even on a large first request.
    while (mNext < n) {
      a(mNext);
      ++mNext;
    }
    if (n == 2) {
      return Z.ONE;
    }
    // Split off the first factor of the ordered product.
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n - 1).divisors()) {
      final int k = d.intValueExact();
      if (k > 1) {
        sum = sum.add(a(k).multiply(a((n - 1) / k + 1)));
      }
    }
    return sum;
  }
}
