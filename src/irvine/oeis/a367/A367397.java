package irvine.oeis.a367;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A367397 Numbers m such that bigomega(m) is the sum of prime indices of some semiprime divisor of m.
 * @author Gregory Morse
 */
public class A367397 extends HeinzPartitionSequence {

  static boolean hasPair(final int[] p) {
    int i = 0;
    int j = p.length - 1;
    while (i < j) {
      final long s = (long) p[i] + p[j];
      if (s == p.length) {
        return true;
      } else if (s > p.length) {
        ++i;
      } else {
        --j;
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A367397() {
    super(false, A367397::hasPair);
  }
}
