package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325170 Heinz numbers of integer partitions with origin-to-boundary graph-distance equal to 2.
 * @author Gregory Morse
 */
public class A325170 extends HeinzPartitionSequence {

  static long distance(final int[] p) {
    long min = p.length;
    for (int k = 0; k < p.length; ++k) {
      min = Math.min(min, (long) p[k] + k);
    }
    return min;
  }

  /** Construct the sequence. */
  public A325170() {
    super(false, p -> distance(p) == 2);
  }
}
