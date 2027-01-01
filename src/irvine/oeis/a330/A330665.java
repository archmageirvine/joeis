package irvine.oeis.a330;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A330665 Number of balanced reduced multisystems of maximal depth whose atoms are the prime indices of n.
 * @author Gregory Morse
 */
public class A330665 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A330665() {
    super(1, Statistic.DEEPEST);
  }
}
