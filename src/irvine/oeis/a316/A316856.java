package irvine.oeis.a316;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A316856 Heinz numbers of integer partitions whose reciprocal sum is an integer.
 * @author Gregory Morse
 */
public class A316856 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316856() {
    super(true, p -> A316855.reciprocalSum(p).isInteger());
  }
}
