package irvine.oeis.a211;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;

/**
 * A211870 Difference between sum of largest parts and sum of smallest parts of all partitions of n into an odd number of parts.
 * number of parts.
 * @author Gregory Morse
 */
public class A211870 extends LambdaSequence {

  /** Construct the sequence. */
  public A211870() {
    super(0, new PartitionGapStatistics(Gaps.UNRESTRICTED, Weight.RANGE, 0, 1)::a);
  }
}
