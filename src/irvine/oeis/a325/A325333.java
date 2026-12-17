package irvine.oeis.a325;

import irvine.oeis.PartMultiplicityStatistics;

/**
 * A325333 Number of integer partitions of n whose multiplicities all appear the same number of times.
 * @author Gregory Morse
 */
public class A325333 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325333() {
    super(0, true, p -> {
      final int[] r = sortedRuns(sortedRuns(p));
      return r[0] == r[r.length - 1];
    });
  }
}
