package irvine.oeis.a003;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A003605 Unique monotonic sequence of nonnegative integers satisfying a(a(n)) = 3n.
 * @author Sean A. Irvine
 */
public class A003605 extends CachedSequence {

  /** Construct the sequence. */
  public A003605() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n < 3) {
      return n == 0 ? Z.ZERO : Z.valueOf(n + 1);
    }
    return a(n / 3).multiply(3 - n % 3).add(a(n / 3 + 1).multiply(n % 3));
  }
}
