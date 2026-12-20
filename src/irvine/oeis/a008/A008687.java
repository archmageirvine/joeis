package irvine.oeis.a008;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A008687 Number of 1's in 2's complement representation of -n.
 * @author Sean A. Irvine
 */
public class A008687 extends CachedSequence {

  /** Construct the sequence. */
  public A008687() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n <= 1 ? Z.valueOf(n) : a((n & 1) + n / 2).add(n & 1);
  }
}
