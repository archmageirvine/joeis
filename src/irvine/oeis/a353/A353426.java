package irvine.oeis.a353;

import irvine.oeis.PartMultiplicityStatistics;

/**
 * A353426 Number of integer partitions of n that are empty or a singleton or whose multiplicities are a sub-multiset that is already counted.
 * @author Gregory Morse
 */
public class A353426 extends PartMultiplicityStatistics {

  private static boolean accept(final int[] p) {
    return p.length <= 1 || (containsRuns(p) && accept(sortedRuns(p)));
  }

  /** Construct the sequence. */
  public A353426() {
    super(0, true, A353426::accept);
  }
}
