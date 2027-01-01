package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A177048 Least k such that k^n starts with n in base 2.
 * @author Gregory Morse
 */
public class A177048 extends Sequence1 {

  private int mN = 0;

  private boolean matches(final long k, final int bits) {
    // Enclose the power between lo and hi times a common power of two.
    // Keep at most 30 significant bits after each multiplication.
    long lo = 1;
    long hi = 1;
    for (int bit = Integer.highestOneBit(mN); bit != 0; bit >>>= 1) {
      lo *= lo;
      hi *= hi;
      int shift = Math.max(0, Long.SIZE - Long.numberOfLeadingZeros(hi) - 30);
      lo >>>= shift;
      hi = ((hi - 1) >>> shift) + 1;
      if ((mN & bit) != 0) {
        lo = Math.multiplyExact(lo, k);
        hi = Math.multiplyExact(hi, k);
        shift = Math.max(0, Long.SIZE - Long.numberOfLeadingZeros(hi) - 30);
        lo >>>= shift;
        hi = ((hi - 1) >>> shift) + 1;
      }
    }
    final int shift = Long.SIZE - Long.numberOfLeadingZeros(hi) - bits;
    if (shift >= 0 && (lo >>> shift) == (hi >>> shift)) {
      return (lo >>> shift) == mN;
    }
    final Z power = Z.valueOf(k).pow(mN);
    return power.shiftRight(power.bitLength() - bits).equals(Z.valueOf(mN));
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    if (Integer.bitCount(mN) == 1) {
      return Z.TWO;
    }
    // Doubling a base just appends zeros; for k >= 2 there are already enough bits.
    final int bits = Integer.SIZE - Integer.numberOfLeadingZeros(mN);
    for (long k = 3; ; k += 2) {
      if (matches(k, bits)) {
        return Z.valueOf(k);
      }
    }
  }
}
