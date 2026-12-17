package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006014 a(n+1) = (n+1)*a(n) + Sum_{k=1..n-1} a(k)*a(n-k).
 * @author Sean A. Irvine
 */
public class A006014 extends CachedSequence {

  /** Construct the sequence. */
  public A006014() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 0; k < n - 1; ++k) {
      sum = sum.add(a(k + 1).multiply(a(n - 1 - k)));
    }
    return sum.add(a(n).multiply(n + 1));
  }
}
