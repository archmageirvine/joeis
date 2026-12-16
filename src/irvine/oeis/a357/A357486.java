package irvine.oeis.a357;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A357486 Heinz numbers of integer partitions with the same length as alternating sum.
 * @author Gregory Morse
 */
public class A357486 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A357486() {
    super(true, p -> p.length == alternating(p));
  }
}
