package irvine.oeis.a340;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A340930 Heinz numbers of integer partitions of even negative rank.
 * @author Gregory Morse
 */
public class A340930 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A340930() {
    super(false, p -> rank(p) < 0 && (rank(p) & 1) == 0);
  }
}
