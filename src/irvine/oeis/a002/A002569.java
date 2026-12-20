package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008284;

/**
 * A002569 Max_{k=0..n} { Number of partitions of n into exactly k parts }.
 * @author Sean A. Irvine
 */
public class A002569 extends Sequence0 {

  private final A008284 mPartitions = new A008284();
  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z max = Z.ONE;
    for (long k = 1; k <= mN; ++k) {
      max = max.max(mPartitions.get(mN, k));
    }
    return max;
  }
}
