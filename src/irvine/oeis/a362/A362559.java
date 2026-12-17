package irvine.oeis.a362;

import irvine.oeis.WeightedPartitionSums;

/**
 * A362559 Number of integer partitions of n whose weighted sum is divisible by n.
 * @author Gregory Morse
 */
public class A362559 extends WeightedPartitionSums {

  /** Construct the sequence. */
  public A362559() {
    super(1, false, p -> weighted(p) % sum(p) == 0);
  }
}
