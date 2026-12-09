package irvine.oeis.a117;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;

/**
 * A117455 Sum of the differences between the largest part and smallest part over all partitions of n into distinct parts.
 * parts.
 * @author Gregory Morse
 */
public class A117455 extends LambdaSequence {

  /** Construct the sequence. */
  public A117455() {
    super(1, new PartitionGapStatistics(Gaps.STRICT, Weight.RANGE, 1, 1)::a);
  }
}
