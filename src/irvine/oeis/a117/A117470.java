package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A117470 Triangle read by rows: T(n,k) is the number of partitions of n in which every integer from the smallest part to the largest part occurs and the difference between the largest part and the smallest part is k (n &gt;= 0, k &gt;= 0).
 * part to the largest part occurs and the difference between the largest part and the smallest part is k (n &gt;=
 * 0, k &gt;= 0).
 * @author Gregory Morse
 */
public class A117470 extends BaseTriangle {

  /** Construct the sequence. */
  public A117470() {
    super(1, 1, 0, n -> (int) ((Functions.SQRT.l(8L * n + 9) - 1) / 2));
  }

  private final PartitionGapStatistics mStats = new PartitionGapStatistics(Gaps.FLAT, Weight.COUNT, 1, 1);

  @Override
  public Z triangleElement(final int n, final int k) {
    return mStats.byRange(n, k);
  }
}
