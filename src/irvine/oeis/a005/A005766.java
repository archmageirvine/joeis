package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005766 a(n) = cost of minimal multiplication-cost addition chain for n.
 * @author Sean A. Irvine
 */
public class A005766 extends CachedSequence {

  /** Construct the sequence. */
  public A005766() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ZERO;
    }
    final int m = n / 2;
    if ((n & 1) == 0) {
      return a(m).add((long) m * m);
    } else {
      return a(m).add((long) m * (m + 2));
    }
  }
}
