package irvine.oeis.a053;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A053079 a(1)=1; a(m+1) = Sum_{k=1..m} gcd(k, a(m+1-k)).
 * @author Sean A. Irvine
 */
public class A053079 extends CachedSequence {

  /** Construct the sequence. */
  public A053079() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(a(k + 1).gcd(Z.valueOf(n - k)));
    }
    return sum;
  }
}
