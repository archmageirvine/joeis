package irvine.oeis.a321;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A321279 Number of z-trees with product A181821(n). Number of connected antichains of multisets with multiset density -1, of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A321279 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A321279() {
    super(1, Statistic.TREE_ANTICHAIN, true);
  }
}
