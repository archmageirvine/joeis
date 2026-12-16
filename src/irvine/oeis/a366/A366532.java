package irvine.oeis.a366;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A366532 Heinz numbers of integer partitions with at least one even and odd part.
 * @author Gregory Morse
 */
public class A366532 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A366532() {
    super(false, p -> odd(p) > 0 && even(p) > 0);
  }
}
