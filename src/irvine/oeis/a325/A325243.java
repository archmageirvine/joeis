package irvine.oeis.a325;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartMultiplicityStatistics;

/**
 * A325243 Number of integer partitions of n with exactly two distinct multiplicities.
 * @author Gregory Morse
 */
public class A325243 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325243() {
    super(0, false, p -> PartitionUtils.distinctCount(sortedRuns(p)) == 2);
  }
}
