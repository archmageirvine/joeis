package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325780 Heinz numbers of perfect integer partitions.
 * @author Gregory Morse
 */
public class A325780 extends HeinzPartitionSequence {

  // Each new distinct part must start exactly after the preceding range of sums.
  static boolean perfect(final int[] p) {
    long total = 0;
    for (int k = p.length - 1; k >= 0; --k) {
      if ((k == p.length - 1 || p[k] != p[k + 1]) && p[k] != total + 1) {
        return false;
      }
      total += p[k];
    }
    return true;
  }

  /** Construct the sequence. */
  public A325780() {
    super(true, p -> perfect(p));
  }
}
