package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A363624 Weighted alternating sum of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A363624 extends HeinzWords {

  /** Construct the sequence. */
  public A363624() {
    super(p -> weighted(p, false));
  }

  /**
   * Compute the alternating weighted sum.
   * @param p partition in decreasing order
   * @param reverse read the partition in increasing order
   * @return weighted sum
   */
  protected static Z weighted(final int[] p, final boolean reverse) {
    long sum = 0;
    for (int k = 0; k < p.length; ++k) {
      final long contribution = (k + 1L) * p[reverse ? p.length - 1 - k : k];
      final int parity = reverse ? p.length - 1 - k : k;
      sum += (parity & 1) == 0 ? contribution : -contribution;
    }
    return Z.valueOf(sum);
  }
}
