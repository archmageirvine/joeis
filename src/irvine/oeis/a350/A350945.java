package irvine.oeis.a350;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A350945 Heinz numbers of integer partitions of which the number of even parts is equal to the number of even conjugate parts.
 * @author Gregory Morse
 */
public class A350945 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A350945() {
    super(true, p -> even(p) == evenDual(p));
  }
}
