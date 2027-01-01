package irvine.oeis.a318;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A318849 Number of orderless tree-partitions of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A318849 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A318849() {
    super(1, Statistic.ORDERLESS, true);
  }
}
