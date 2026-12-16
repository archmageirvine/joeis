package irvine.oeis.a357;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A357485 Heinz numbers of integer partitions with the same length as reverse-alternating sum.
 * @author Gregory Morse
 */
public class A357485 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A357485() {
    super(true, p -> (p.length & 1) != 0 && p.length == alternating(p));
  }
}
