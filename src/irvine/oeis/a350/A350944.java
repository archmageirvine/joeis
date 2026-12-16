package irvine.oeis.a350;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A350944 Heinz numbers of integer partitions of which the number of odd parts is equal to the number of odd conjugate parts.
 * @author Gregory Morse
 */
public class A350944 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A350944() {
    super(true, p -> odd(p) == alternating(p));
  }
}
