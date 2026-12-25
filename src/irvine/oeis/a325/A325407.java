package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325407 Nonprime Heinz numbers of multiples of triangular partitions, or of finite arithmetic progressions with offset 0.
 * @author Gregory Morse
 */
public class A325407 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325407() {
    super(true, p -> p.length > 1 && sameStep(p));
  }

  private static boolean sameStep(final int[] p) {
    final int step = p[p.length - 1];
    for (int k = 1; k < p.length; ++k) {
      if (p[k - 1] - p[k] != step) {
        return false;
      }
    }
    return true;
  }
}
