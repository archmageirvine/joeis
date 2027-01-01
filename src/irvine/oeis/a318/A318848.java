package irvine.oeis.a318;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A318848 Number of complete tree-partitions of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A318848 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A318848() {
    super(1, Statistic.COMPLETE, true);
  }
}
