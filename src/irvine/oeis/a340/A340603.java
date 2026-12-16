package irvine.oeis.a340;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A340603 Heinz numbers of integer partitions of odd rank.
 * @author Gregory Morse
 */
public class A340603 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A340603() {
    super(false, p -> (rank(p) & 1) != 0);
  }
}
