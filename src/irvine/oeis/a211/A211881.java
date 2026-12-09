package irvine.oeis.a211;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;

/**
 * A211881 Difference between sum of largest parts and sum of smallest parts of all partitions of n into an even number of parts.
 * number of parts.
 * @author Gregory Morse
 */
public class A211881 extends LambdaSequence {

  /** Construct the sequence. */
  public A211881() {
    super(0, new PartitionGapStatistics(Gaps.UNRESTRICTED, Weight.RANGE, 1, 0)::a);
  }
}
