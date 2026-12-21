package irvine.oeis.a325;

import irvine.oeis.PartMultiplicityStatistics;
import irvine.oeis.PartitionFrequencies;

/**
 * A325285 Number of integer partitions of n whose omega-sequence has repeated parts.
 * @author Gregory Morse
 */
public class A325285 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325285() {
    super(0, false, p -> !strict(PartitionFrequencies.omega(p)));
  }
}
