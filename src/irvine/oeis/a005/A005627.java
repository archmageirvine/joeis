package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000625;

/**
 * A005627 Number of achiral planted steric ternary trees with n non-leaf nodes.
 * @author Sean A. Irvine
 */
public class A005627 extends CachedSequence {

  private final DirectSequence mSteric = DirectSequence.forceCreate(0, new A000625());

  /** Construct the sequence. */
  public A005627() {
    super(0);
  }

  Z getS(final int n) {
    return mSteric.a(n);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 0; k <= (n - 1) / 2; ++k) {
      sum = sum.add(getS(k).multiply(a(n - 2L * k - 1)));
    }
    return sum;
  }
}
