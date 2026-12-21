package irvine.oeis.a364;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A364532 Positive integers with a prime index equal to the sum of prime indices of some nonprime divisor. Heinz numbers of a variation of sum-full partitions.
 * @author Gregory Morse
 */
public class A364532 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A364532() {
    super(false, A364531::hasSum);
  }
}
