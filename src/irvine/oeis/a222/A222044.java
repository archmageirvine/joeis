package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;

/**
 * A222044 Sum of smallest parts of all partitions of n into an odd number of parts.
 * @author Gregory Morse
 */
public class A222044 extends LambdaSequence {

  /** Construct the sequence. */
  public A222044() {
    super(0, new PartitionGapStatistics(Gaps.UNRESTRICTED, Weight.MINIMUM, 0, 1)::a);
  }
}
