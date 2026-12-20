package irvine.oeis.a000;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A000994 Shifts 2 places left under binomial transform.
 * @author Sean A. Irvine
 */
public class A000994 extends CachedSequence {

  /** Construct the sequence. */
  public A000994() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 2;
    if (n <= 1) {
      return n == -1 ? Z.ZERO : Z.ONE;
    }
    Z sum = Z.ONE;
    for (int k = 2; k <= n; ++k) {
      sum = sum.add(Binomial.binomial(n, k).multiply(a(k)));
    }
    return sum;
  }
}
