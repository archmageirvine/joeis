package irvine.oeis.a342;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A342522 Heinz numbers of integer partitions with constant (equal) first quotients.
 * @author Gregory Morse
 */
public class A342522 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A342522() {
    super(true, p -> ratios(p, 0, false));
  }
}
