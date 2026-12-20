package irvine.oeis.a048;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A048287 Number of semiorders on n labeled nodes whose incomparability graph is connected.
 * @author Sean A. Irvine
 */
public class A048287 extends CachedSequence {

  /** Construct the sequence. */
  public A048287() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    Z sum = (n & 1) == 1 ? Z.ONE : Z.NEG_ONE;
    for (int k = 1; k < n; ++k) {
      sum = sum.add(Binomial.binomial(n, k).multiply(a(k)).multiply(a(n - k)));
    }
    return sum;
  }
}
