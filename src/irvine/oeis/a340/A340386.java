package irvine.oeis.a340;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A340386 Heinz numbers of integer partitions with an odd number of parts, the greatest of which is odd.
 * @author Gregory Morse
 */
public class A340386 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A340386() {
    super(false, p -> (p.length & p[0] & 1) != 0);
  }
}
