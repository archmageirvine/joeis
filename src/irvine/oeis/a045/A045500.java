package irvine.oeis.a045;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A045500 Fifth-from-right diagonal of triangle A121207.
 * @author Sean A. Irvine
 */
public class A045500 extends CachedSequence {

  /** Construct the sequence. */
  public A045500() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(Binomial.binomial(n + 3, k + 4).multiply(a(k)));
    }
    return sum;
  }
}
