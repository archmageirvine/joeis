package irvine.oeis.a350;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A350848 Heinz numbers of integer partitions for which the number of even conjugate parts is equal to the number of odd conjugate parts.
 * @author Gregory Morse
 */
public class A350848 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A350848() {
    super(true, p -> evenDual(p) == alternating(p));
  }
}
