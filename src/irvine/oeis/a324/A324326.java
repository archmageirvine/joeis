package irvine.oeis.a324;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A324326 Number of crossing multiset partitions of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A324326 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A324326() {
    super(1, Statistic.CROSSING, true);
  }
}
