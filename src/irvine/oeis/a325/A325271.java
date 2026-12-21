package irvine.oeis.a325;

import irvine.oeis.PartMultiplicityStatistics;
import irvine.oeis.PartitionFrequencies;

/**
 * A325271 Number of integer partitions of n with frequency depth round(sqrt(n)).
 * @author Gregory Morse
 */
public class A325271 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325271() {
    super(0, true, p -> PartitionFrequencies.omega(p).length == Math.round(Math.sqrt(sum(p))));
  }
}
