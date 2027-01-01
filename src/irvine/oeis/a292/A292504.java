package irvine.oeis.a292;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A292504 Number of orderless tree-factorizations of n.
 * @author Gregory Morse
 */
public class A292504 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A292504() {
    super(1, Statistic.ORDERLESS);
  }
}
