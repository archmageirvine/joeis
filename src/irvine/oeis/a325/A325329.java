package irvine.oeis.a325;

import irvine.oeis.PartMultiplicityStatistics;

/**
 * A325329 Number of integer partitions of n whose multiplicities appear with distinct multiplicities.
 * @author Gregory Morse
 */
public class A325329 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325329() {
    super(0, true, p -> strict(sortedRuns(sortedRuns(p))));
  }
}
