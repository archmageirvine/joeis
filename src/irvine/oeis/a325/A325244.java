package irvine.oeis.a325;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartMultiplicityStatistics;

/**
 * A325244 Number of integer partitions of n with one fewer distinct multiplicities than distinct parts.
 * @author Gregory Morse
 */
public class A325244 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325244() {
    super(0, false, p -> PartitionUtils.distinctCount(sortedRuns(p)) + 1 == PartitionUtils.distinctCount(p));
  }
}
