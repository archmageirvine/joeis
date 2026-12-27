package irvine.oeis.a318;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A318560 Number of combinatory separations of a multiset whose multiplicities are the prime indices of n in weakly decreasing order.
 * @author Gregory Morse
 */
public class A318560 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A318560() {
    super(1, Statistic.TYPES, true);
  }
}
