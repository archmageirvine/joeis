package irvine.oeis.a117;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;

/**
 * A117457 Number of parts in all partitions of n in which every integer from the smallest part to the largest part occurs as a part.
 * occurs as a part.
 * @author Gregory Morse
 */
public class A117457 extends LambdaSequence {

  /** Construct the sequence. */
  public A117457() {
    super(1, new PartitionGapStatistics(Gaps.FLAT, Weight.LENGTH, 1, 1)::a);
  }
}
