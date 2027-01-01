package irvine.oeis.a281;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A281119 Number of complete tree-factorizations of n &gt;= 2.
 * @author Gregory Morse
 */
public class A281119 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A281119() {
    super(2, Statistic.COMPLETE);
  }
}
