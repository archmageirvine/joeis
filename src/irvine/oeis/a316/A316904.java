package irvine.oeis.a316;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A316904 Heinz numbers of aperiodic integer partitions into relatively prime parts whose reciprocal sum is an integer.
 * @author Gregory Morse
 */
public class A316904 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316904() {
    super(false, p -> A316888.coprime(p) && A316888.aperiodic(p) && A316855.reciprocalSum(p).isInteger());
  }
}
