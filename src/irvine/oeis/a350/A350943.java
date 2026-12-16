package irvine.oeis.a350;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A350943 Heinz numbers of integer partitions of which the number of even conjugate parts is equal to the number of odd parts.
 * @author Gregory Morse
 */
public class A350943 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A350943() {
    super(true, p -> evenDual(p) == odd(p));
  }
}
