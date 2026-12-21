package irvine.oeis.a390;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A390444 Number of multisets whose first sums are the prime indices of 2n + 1.
 * @author Gregory Morse
 */
public class A390444 extends HeinzWords {

  // Each member of a preimage is alternately x + c or c - x, with x the first member.
  static long preimages(final int[] p) {
    long lo = 1;
    long hi = Integer.MAX_VALUE;
    long c = 0;
    for (int k = p.length - 1; k >= 0; --k) {
      if (((p.length - k) & 1) != 0) {
        hi = Math.min(hi, p[k] / 2 - c);
      } else {
        lo = Math.max(lo, c - p[k] / 2);
      }
      c = p[k] - c;
    }
    return Math.max(0, hi - lo + 1);
  }

  /** Construct the sequence. */
  public A390444() {
    super(1, p -> p.length == 0 ? new Z[] {Z.ZERO} : p[p.length - 1] == 1 ? new Z[0] : new Z[] {Z.valueOf(preimages(p))});
  }
}
