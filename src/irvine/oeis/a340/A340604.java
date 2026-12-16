package irvine.oeis.a340;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A340604 Heinz numbers of integer partitions of odd positive rank.
 * @author Gregory Morse
 */
public class A340604 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A340604() {
    super(false, p -> rank(p) > 0 && (rank(p) & 1) != 0);
  }
}
