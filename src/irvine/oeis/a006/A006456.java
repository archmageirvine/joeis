package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006456 Number of compositions (ordered partitions) of n into squares.
 * @author Sean A. Irvine
 */
public class A006456 extends CachedSequence {

  /** Construct the sequence. */
  public A006456() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k * k <= n; ++k) {
      sum = sum.add(a(n - (long) k * k));
    }
    return sum;
  }
}
