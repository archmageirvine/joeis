package irvine.oeis.a117;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;

/**
 * A117467 The smallest part summed over all partitions of n in which every integer from the smallest part to the largest part occurs.
 * largest part occurs.
 * @author Gregory Morse
 */
public class A117467 extends LambdaSequence {

  /** Construct the sequence. */
  public A117467() {
    super(1, new PartitionGapStatistics(Gaps.FLAT, Weight.MINIMUM, 1, 1)::a);
  }
}
