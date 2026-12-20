package irvine.oeis.a039;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a008.A008284;

/**
 * A039809 For n &gt; 1, a(n) doubles under the transform T, where Ta is the matrix product of partition triangle A008284 with a, with a(1) = 1.
 * @author Sean A. Irvine
 */
public class A039809 extends CachedSequence {

  private final A008284 mPartitions = new A008284();

  /** Construct the sequence. */
  public A039809() {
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
      sum = sum.add(a(k).multiply(mPartitions.get(n, k)));
    }
    return sum;
  }
}
