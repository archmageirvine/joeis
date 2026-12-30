package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A213714 Inverse function for injection A005187.
 * @author Gregory Morse
 */
public class A213714 extends Sequence0 {

  private long mN = -1;

  /**
   * Invert the strictly increasing map k to 2k minus the binary weight of k.
   * @param n nonnegative target
   * @return the preimage, or zero if none exists
   */
  public static long inverse(final long n) {
    long k = n / 2;
    while (k - (n - k) < Long.bitCount(k)) {
      ++k;
    }
    return k - (n - k) == Long.bitCount(k) ? k : 0;
  }

  @Override
  public Z next() {
    return Z.valueOf(inverse(++mN));
  }
}
