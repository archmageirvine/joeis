package irvine.oeis.a325;

import irvine.oeis.PartMultiplicityStatistics;
import irvine.oeis.PartitionFrequencies;

/**
 * A325267 Number of integer partitions of n with omicron 2.
 * @author Gregory Morse
 */
public class A325267 extends PartMultiplicityStatistics {

  private static int omicron(final int[] p) {
    final int[] omega = PartitionFrequencies.omega(p);
    return omega[omega.length - 2];
  }

  /** Construct the sequence. */
  public A325267() {
    super(0, false, p -> p.length > 1 && omicron(p) == 2);
  }
}
