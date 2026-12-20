package irvine.oeis.a039;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a008.A008284;

/**
 * A039808 Shifts left under transform T where Ta is product of Partition Triangle A008284 with a.
 * @author Sean A. Irvine
 */
public class A039808 extends CachedSequence {

  private final A008284 mPartitions = new A008284();

  /** Construct the sequence. */
  public A039808() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final long n = index.longValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (long k = 1; k < n; ++k) {
      sum = sum.add(a(k).multiply(mPartitions.get(n - 1, k)));
    }
    return sum;
  }
}
