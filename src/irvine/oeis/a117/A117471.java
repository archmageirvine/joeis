package irvine.oeis.a117;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;

/**
 * A117471 The difference between the largest part and the smallest part summed over all those partitions of n in which every integer from the smallest part to the largest part occurs.
 * which every integer from the smallest part to the largest part occurs.
 * @author Gregory Morse
 */
public class A117471 extends LambdaSequence {

  /** Construct the sequence. */
  public A117471() {
    super(1, new PartitionGapStatistics(Gaps.FLAT, Weight.RANGE, 1, 1)::a);
  }
}
