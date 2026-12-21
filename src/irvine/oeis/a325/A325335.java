package irvine.oeis.a325;

import irvine.oeis.PartMultiplicityStatistics;
import irvine.oeis.PartitionFrequencies;

/**
 * A325335 Number of integer partitions of n with adjusted frequency depth 4 whose parts cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A325335 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325335() {
    super(0, false, p -> initial(p) && PartitionFrequencies.omega(p).length == 4);
  }
}
