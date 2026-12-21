package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325781 Heinz numbers of complete integer partitions.
 * @author Gregory Morse
 */
public class A325781 extends HeinzPartitionSequence {

  static boolean complete(final int[] p) {
    long total = 0;
    for (int k = p.length - 1; k >= 0; --k) {
      if (p[k] > total + 1) {
        return false;
      }
      total += p[k];
    }
    return true;
  }

  /** Construct the sequence. */
  public A325781() {
    super(true, p -> complete(p));
  }
}
