package irvine.oeis.a001;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A001187 Number of connected labeled graphs with n nodes.
 * @author Sean A. Irvine
 */
public class A001187 extends CachedSequence {

  /** Construct the sequence. */
  public A001187() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    Z sum = Z.ONE.shiftLeft((long) (n - 1) * n / 2);
    // Subtract graphs according to the component containing the first vertex.
    for (int k = 1; k < n; ++k) {
      final long shift = (long) (n - k - 1) * (n - k) / 2;
      sum = sum.subtract(Binomial.binomial(n - 1, k - 1).multiply(a(k)).shiftLeft(shift));
    }
    return sum;
  }
}
