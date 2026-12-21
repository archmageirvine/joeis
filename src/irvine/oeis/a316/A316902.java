package irvine.oeis.a316;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A316902 Heinz numbers of aperiodic integer partitions whose reciprocal sum is an integer.
 * @author Gregory Morse
 */
public class A316902 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316902() {
    super(false, p -> A316888.aperiodic(p) && A316855.reciprocalSum(p).isInteger());
  }
}
