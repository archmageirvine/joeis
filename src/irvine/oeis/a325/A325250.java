package irvine.oeis.a325;

import irvine.oeis.PartMultiplicityStatistics;
import irvine.oeis.PartitionFrequencies;

/**
 * A325250 Number of integer partitions of n whose omega-sequence is strict (no repeated parts).
 * @author Gregory Morse
 */
public class A325250 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325250() {
    super(0, true, p -> strict(PartitionFrequencies.omega(p)));
  }
}
