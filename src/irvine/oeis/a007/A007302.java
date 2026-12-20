package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A007302 Optimal cost function between two processors at distance n.
 * @author Sean A. Irvine
 */
public class A007302 extends CachedSequence {

  /** Construct the sequence. */
  public A007302() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    return (n & 1) == 0 ? a(n / 2) : a((n + 1) / 4).add(1);
  }
}
