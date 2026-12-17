package irvine.oeis.a336;

import irvine.oeis.PartMultiplicityStatistics;

/**
 * A336866 Number of integer partitions of n without all distinct multiplicities.
 * @author Gregory Morse
 */
public class A336866 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A336866() {
    super(0, false, p -> !strict(sortedRuns(p)));
  }
}
