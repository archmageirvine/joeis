package irvine.oeis.a321;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A321227 Number of connected multiset partitions with multiset density -1 of strongly normal multisets of size n.
 * @author Gregory Morse
 */
public class A321227 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A321227() {
    super(0, Statistic.TREE, false);
  }
}
