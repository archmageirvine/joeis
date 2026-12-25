package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A363219 Twice the median of the conjugate of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A363219 extends HeinzWords {

  /** Construct the sequence. */
  public A363219() {
    super(A363219::median);
  }

  private static Z median(final int[] p) {
    if (p.length == 0) {
      return Z.ZERO;
    }
    final int a = (p[0] + 1) / 2;
    final int b = p[0] / 2 + 1;
    long total = 0;
    for (final int part : p) {
      total += part >= b ? 2 : part >= a ? 1 : 0;
    }
    return Z.valueOf(total);
  }
}
