package irvine.oeis.a281;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A281118 a(1)=1, a(n&gt;1) = number of tree-factorizations of n.
 * @author Gregory Morse
 */
public class A281118 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A281118() {
    super(1, Statistic.TREE_PARTITIONS);
  }
}
