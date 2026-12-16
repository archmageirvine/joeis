package irvine.oeis.a340;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A340787 Heinz numbers of integer partitions of positive rank.
 * @author Gregory Morse
 */
public class A340787 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A340787() {
    super(false, p -> rank(p) > 0);
  }
}
