package irvine.oeis.a363;

import irvine.oeis.WeightedPartitionSums;

/**
 * A363526 Number of integer partitions of n with reverse-weighted sum 3*n.
 * @author Gregory Morse
 */
public class A363526 extends WeightedPartitionSums {

  /** Construct the sequence. */
  public A363526() {
    super(0, true, p -> weighted(p) == (p.length - 2L) * sum(p));
  }
}
