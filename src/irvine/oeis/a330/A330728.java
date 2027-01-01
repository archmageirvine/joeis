package irvine.oeis.a330;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A330728 Number of balanced reduced multisystems of maximum depth whose degrees (atom multiplicities) are the prime indices of n.
 * @author Gregory Morse
 */
public class A330728 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A330728() {
    super(1, Statistic.DEEPEST, true);
  }
}
