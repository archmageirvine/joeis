package irvine.oeis.a117;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;

/**
 * A117469 The largest part summed over all partitions of n in which every integer from the smallest part to the largest part occurs.
 * largest part occurs.
 * @author Gregory Morse
 */
public class A117469 extends LambdaSequence {

  /** Construct the sequence. */
  public A117469() {
    super(1, new PartitionGapStatistics(Gaps.FLAT, Weight.MAXIMUM, 1, 1)::a);
  }
}
