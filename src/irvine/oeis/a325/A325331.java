package irvine.oeis.a325;

import irvine.oeis.PartMultiplicityStatistics;

/**
 * A325331 Number of integer partitions of n whose multiplicities appear with distinct multiplicities that cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A325331 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325331() {
    super(0, true, p -> {
      final int[] r = sortedRuns(sortedRuns(p));
      return strict(r) && initial(r);
    });
  }
}
