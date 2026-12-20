package irvine.oeis.a007;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a182.A182927;

/**
 * A007837 Number of partitions of n-set with distinct block sizes.
 * @author Sean A. Irvine
 */
public class A007837 extends CachedSequence {

  private final DirectSequence mRows = new A182927();

  /** Construct the sequence. */
  public A007837() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(Binomial.binomial(n - 1, k - 1).multiply(mRows.a(k)).multiply(a(n - k)));
    }
    return sum;
  }
}
