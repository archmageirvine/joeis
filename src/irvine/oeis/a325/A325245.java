package irvine.oeis.a325;

import irvine.oeis.PartMultiplicityStatistics;
import irvine.oeis.PartitionFrequencies;

/**
 * A325245 Number of integer partitions of n with adjusted frequency depth 3.
 * @author Gregory Morse
 */
public class A325245 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325245() {
    super(0, false, p -> PartitionFrequencies.omega(p).length == 3);
  }
}
