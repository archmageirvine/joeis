package irvine.oeis.a341;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A341448 Heinz numbers of integer partitions of type OO.
 * @author Gregory Morse
 */
public class A341448 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A341448() {
    super(false, p -> (odd(p) & even(p) & 1) != 0);
  }
}
