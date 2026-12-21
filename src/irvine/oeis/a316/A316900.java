package irvine.oeis.a316;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A316900 Heinz numbers of integer partitions into relatively prime parts whose reciprocal sum is an integer.
 * @author Gregory Morse
 */
public class A316900 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316900() {
    super(false, p -> A316888.coprime(p) && A316855.reciprocalSum(p).isInteger());
  }
}
