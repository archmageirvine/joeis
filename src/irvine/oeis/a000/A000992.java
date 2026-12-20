package irvine.oeis.a000;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A000992 "Half-Catalan numbers": a(n) = Sum_{k=1..floor(n/2)} a(k)*a(n-k) with a(1) = 1.
 * @author Sean A. Irvine
 */
public class A000992 extends CachedSequence {

  /** Construct the sequence. */
  public A000992() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    final int lim = n / 2;
    for (int k = 1, j = n - 1; k <= lim; ++k, --j) {
      sum = sum.add(a(j).multiply(a(k)));
    }
    return sum;
  }
}
