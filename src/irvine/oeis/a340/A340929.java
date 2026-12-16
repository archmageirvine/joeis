package irvine.oeis.a340;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A340929 Heinz numbers of integer partitions of odd negative rank.
 * @author Gregory Morse
 */
public class A340929 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A340929() {
    super(false, p -> rank(p) < 0 && (rank(p) & 1) != 0);
  }
}
