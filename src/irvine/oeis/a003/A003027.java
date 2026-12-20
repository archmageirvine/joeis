package irvine.oeis.a003;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A003027 Number of weakly connected digraphs with n labeled nodes.
 * @author Sean A. Irvine
 */
public class A003027 extends CachedSequence {

  /** Construct the sequence. */
  public A003027() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      final long m = n - k;
      sum = sum.add(Binomial.binomial(n - 1, k - 1).multiply(a(k)).shiftLeft(m * (m - 1)));
    }
    return Z.ONE.shiftLeft((long) n * (n - 1)).subtract(sum);
  }
}
