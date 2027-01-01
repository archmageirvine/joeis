package irvine.oeis.a318;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A318812 Number of total multiset partitions of the multiset of prime indices of n. Number of total factorizations of n.
 * @author Gregory Morse
 */
public class A318812 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A318812() {
    super(1, Statistic.BALANCED);
  }
}
