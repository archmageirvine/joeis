package irvine.oeis.a022;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A022828 a(n) = absolute value of ( a([ (n+1)/2 ]) - a([ (n+1)/3 ])+...+((-1)^n)a([ (n+1)/n ]) ).
 * @author Sean A. Irvine
 */
public class A022828 extends CachedSequence {

  /** Construct the sequence. */
  public A022828() {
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
      sum = sum.signedAdd((k & 1) == 0, a((n + 1) / k - 1));
    }
    return sum.abs();
  }
}
