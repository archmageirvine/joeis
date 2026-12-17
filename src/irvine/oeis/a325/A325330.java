package irvine.oeis.a325;

import irvine.oeis.PartMultiplicityStatistics;

/**
 * A325330 Number of integer partitions of n whose multiplicities have multiplicities that cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A325330 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325330() {
    super(0, true, p -> initial(sortedRuns(sortedRuns(p))));
  }
}
