package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;

/**
 * A222048 Sum of largest parts of all partitions of n into an even number of parts.
 * @author Gregory Morse
 */
public class A222048 extends LambdaSequence {

  /** Construct the sequence. */
  public A222048() {
    super(0, new PartitionGapStatistics(Gaps.UNRESTRICTED, Weight.MAXIMUM, 1, 0)::a);
  }
}
