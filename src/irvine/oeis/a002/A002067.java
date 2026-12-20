package irvine.oeis.a002;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A002067 a(n) = Sum_{k=0..n-1} binomial(2*n,2*k)*a(k)*a(n-k-1).
 * @author Sean A. Irvine
 */
public class A002067 extends CachedSequence {

  /** Construct the sequence. */
  public A002067() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z s = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      s = s.add(Binomial.binomial(2L * n, 2L * k).multiply(a(k)).multiply(a(n - k - 1)));
    }
    return s;
  }
}
