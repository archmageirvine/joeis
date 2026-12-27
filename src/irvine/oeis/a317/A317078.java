package irvine.oeis.a317;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A317078 Number of connected multiset partitions of strongly normal multisets of size n.
 * @author Gregory Morse
 */
public class A317078 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A317078() {
    super(0, Statistic.CONNECTED, false);
  }
}
