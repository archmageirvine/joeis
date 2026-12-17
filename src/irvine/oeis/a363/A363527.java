package irvine.oeis.a363;

import irvine.oeis.WeightedPartitionSums;

/**
 * A363527 Number of integer partitions of n with weighted sum 3*n.
 * @author Gregory Morse
 */
public class A363527 extends WeightedPartitionSums {

  /** Construct the sequence. */
  public A363527() {
    super(0, true, p -> weighted(p) == 3 * sum(p));
  }
}
