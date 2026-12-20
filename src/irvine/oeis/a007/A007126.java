package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000088;
import irvine.oeis.a002.A002854;

/**
 * A007126 Number of connected rooted strength 1 Eulerian graphs with n nodes.
 * @author Sean A. Irvine
 */
public class A007126 extends CachedSequence {

  private final DirectSequence mGraphs = DirectSequence.create(0, new A000088());
  private final DirectSequence mRooted = DirectSequence.create(1, new A002854());

  /** Construct the sequence. */
  public A007126() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    Z sum = mGraphs.a(n - 1);
    for (int k = 1; k < n; ++k) {
      sum = sum.subtract(a(k).multiply(mRooted.a(n - k)));
    }
    return sum;
  }
}
