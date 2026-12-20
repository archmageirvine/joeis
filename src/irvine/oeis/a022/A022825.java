package irvine.oeis.a022;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A022825 a(n) = a([ n/2 ]) + a([ n/3 ]) + . . . + a([ n/n ]) for n &gt; 1, a(1) = 1.
 * @author Sean A. Irvine
 */
public class A022825 extends CachedSequence {

  /** Construct the sequence. */
  public A022825() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    if (n < 2) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 2; k <= n; ++k) {
      sum = sum.add(a(n / k));
    }
    return sum;
  }
}
