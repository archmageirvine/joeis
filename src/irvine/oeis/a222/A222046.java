package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;

/**
 * A222046 Difference between sums of smallest parts of all partitions of n into odd number of parts and into even number of parts.
 * number of parts.
 * @author Gregory Morse
 */
public class A222046 extends LambdaSequence {

  /** Construct the sequence. */
  public A222046() {
    super(0, new PartitionGapStatistics(Gaps.UNRESTRICTED, Weight.MINIMUM, -1, 1)::a);
  }
}
