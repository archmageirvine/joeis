package irvine.oeis.a117;

import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A117456 Triangle read by rows: T(n,k) is the number of partitions of n in which every integer from the smallest part to the largest part occurs and the number of parts is k (1&lt;=k&lt;=n).
 * part to the largest part occurs and the number of parts is k (1&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A117456 extends LambdaTriangle {

  /** Construct the sequence. */
  public A117456() {
    super(1, 1, 1, new PartitionGapStatistics(Gaps.FLAT, Weight.COUNT, 1, 1)::byLength);
  }
}
