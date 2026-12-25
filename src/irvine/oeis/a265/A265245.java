package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.partition.AdditivePartitionStatistic;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A265245 Triangle read by rows: T(n,k) is the number of partitions of n for which the sum of the squares of the parts is k (n&gt;=0, k&gt;=0).
 * @author Gregory Morse
 */
public class A265245 extends BaseTriangle {
  private final AdditivePartitionStatistic mCounts = new AdditivePartitionStatistic(k -> k * k);

  /** Construct the sequence. */
  public A265245() {
    super(0, 0, 0, n -> n * n + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.count(n, k);
  }
}
