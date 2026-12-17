package irvine.oeis.a022;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A022827 a(n) = absolute value of ( a([ n/2 ]) - a([ n/3 ]) + ... + ((-1)^n)a([ n/n ]) ).
 * @author Sean A. Irvine
 */
public class A022827 extends CachedSequence {

  /** Construct the sequence. */
  public A022827() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() + 1;
    if (n < 2) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 2; k <= n; ++k) {
      sum = sum.signedAdd((k & 1) == 0, a(n / k - 1));
    }
    return sum.abs();
  }
}
