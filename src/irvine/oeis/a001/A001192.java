package irvine.oeis.a001;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A001192 Number of full sets of size n.
 * @author Sean A. Irvine
 */
public class A001192 extends CachedSequence {

  /** Construct the sequence. */
  public A001192() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n > 62) {
      throw new UnsupportedOperationException();
    }
    final long p = (1L << n) + n - 1;
    Z s = Binomial.binomial(p, n);
    if ((n & 1) == 1) {
      s = s.negate();
    }
    long u = 1;
    for (int k = 0; k < n; ++k) {
      final Z t = Binomial.binomial(p + u - k, n - k).multiply(a(k));
      s = s.signedAdd(((n - k) & 1) == 1, t);
      u <<= 1;
    }
    return s;
  }
}
