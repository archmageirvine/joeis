package irvine.oeis.a340;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A340605 Heinz numbers of integer partitions of even positive rank.
 * @author Gregory Morse
 */
public class A340605 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A340605() {
    super(false, p -> rank(p) > 0 && (rank(p) & 1) == 0);
  }
}
