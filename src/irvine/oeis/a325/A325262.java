package irvine.oeis.a325;

import irvine.oeis.PartMultiplicityStatistics;
import irvine.oeis.PartitionFrequencies;

/**
 * A325262 Number of integer partitions of n whose omega-sequence does not cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A325262 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325262() {
    super(0, false, p -> !initial(PartitionFrequencies.omega(p)));
  }
}
