package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A002516 Earliest sequence with a(a(n)) = 2n.
 * @author Sean A. Irvine
 */
public class A002516 extends CachedSequence {

  /** Construct the sequence. */
  public A002516() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n < 1) {
      return Z.ZERO;
    }
    final int t = n / 2;
    if ((n & 1) == 0) {
      return a(t).multiply2();
    }
    // Note t == (n-1)/2
    final long v = 2 * t - 5;
    final long u = 6L * t + 1;
    final long w;
    if ((t & 1) == 0) {
      w = u - v;
    } else {
      w = u + v;
    }
    return Z.valueOf(w / 2);
  }
}
