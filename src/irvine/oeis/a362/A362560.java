package irvine.oeis.a362;

import irvine.oeis.WeightedPartitionSums;

/**
 * A362560 Number of integer partitions of n whose weighted sum is not divisible by n.
 * @author Gregory Morse
 */
public class A362560 extends WeightedPartitionSums {

  /** Construct the sequence. */
  public A362560() {
    super(1, false, p -> weighted(p) % sum(p) != 0);
  }
}
