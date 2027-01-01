package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A333008 Square roots of perfect squares which are sum of two nonzero pentagonal numbers (A333007).
 * @author Gregory Morse
 */
public class A333008 extends Sequence1 {

  private long mN;

  private static boolean isSum(final long square) {
    long i = 1;
    long lo = 1;
    long j = 1;
    long hi = 1;
    while (hi < square) {
      hi += 3 * j++ + 1;
    }
    while (i <= j) {
      if (lo == square - hi) {
        return true;
      }
      if (lo < square - hi) {
        lo += 3 * i++ + 1;
      } else {
        hi -= 3 * --j + 1;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    do {
      ++mN;
    } while (!isSum(Math.multiplyExact(mN, mN)));
    return Z.valueOf(mN);
  }
}
