package irvine.oeis.a045;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A045501 Third-from-right diagonal of triangle A121207.
 * @author Sean A. Irvine
 */
public class A045501 extends CachedSequence {

  /** Construct the sequence. */
  public A045501() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n <= 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(Binomial.binomial(n + 1, k + 2).multiply(a(k + 1)));
    }
    return sum;
  }
}
