package irvine.oeis.a318;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A318846 Number of balanced reduced multisystems whose atoms cover an initial interval of positive integers with multiplicities equal to the prime indices of n.
 * @author Gregory Morse
 */
public class A318846 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A318846() {
    super(1, Statistic.BALANCED, true);
  }
}
