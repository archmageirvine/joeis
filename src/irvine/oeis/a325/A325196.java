package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325196 Heinz numbers of integer partitions such that the difference between the length of the minimal triangular partition containing and the maximal triangular partition contained in the Young diagram is 1.
 * @author Gregory Morse
 */
public class A325196 extends HeinzPartitionSequence {

  static long gap(final int[] p) {
    long max = p.length;
    for (int k = 0; k < p.length; ++k) {
      max = Math.max(max, (long) p[k] + k);
    }
    return max - A325170.distance(p);
  }

  /** Construct the sequence. */
  public A325196() {
    super(false, p -> gap(p) == 1);
  }
}
