package irvine.oeis.a317;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A317755 Number of multiset partitions of strongly normal multisets of size n such that the blocks have empty intersection.
 * @author Gregory Morse
 */
public class A317755 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A317755() {
    super(1, Statistic.EMPTY_INTERSECTION, false);
  }
}
