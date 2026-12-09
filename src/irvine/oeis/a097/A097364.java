package irvine.oeis.a097;

import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A097364 Triangle read by rows, 0 &lt;= k &lt; n: T(n,k) = number of partitions of n such that the differences between greatest and smallest parts are k.
 * between greatest and smallest parts are k.
 * @author Gregory Morse
 */
public class A097364 extends LambdaTriangle {

  /** Construct the sequence. */
  public A097364() {
    super(1, 1, 0, new PartitionGapStatistics(Gaps.UNRESTRICTED, Weight.COUNT, 1, 1)::byRange);
  }
}
