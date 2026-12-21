package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325179 Heinz numbers of integer partitions such that the difference between the length of the minimal square containing and the maximal square contained in the Young diagram is 1.
 * @author Gregory Morse
 */
public class A325179 extends HeinzPartitionSequence {

  private static int durfee(final int[] p) {
    int k = 0;
    while (k < p.length && p[k] > k) {
      ++k;
    }
    return k;
  }

  /** Construct the sequence. */
  public A325179() {
    super(false, p -> Math.max(p[0], p.length) - durfee(p) == 1);
  }
}
