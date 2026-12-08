package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;

/**
 * A222045 Sum of smallest parts of all partitions of n into an even number of parts.
 * @author Gregory Morse
 */
public class A222045 extends LambdaSequence {

  /** Construct the sequence. */
  public A222045() {
    super(0, new PartitionGapStatistics(Gaps.UNRESTRICTED, Weight.MINIMUM, 1, 0)::a);
  }
}
