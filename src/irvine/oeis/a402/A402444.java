package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402444 Least positive number of moves that restore both the piles and the mark on a circle of n bowls initially holding one stone each, when each move distributes the marked bowl's stones clockwise and marks the last recipient.
 * @author Sean A. Irvine
 */
public class A402444 extends Sequence1 {

  // After Alper Ferudun

  private long mN = 0;

  private static Z s(final long d) {
    if (d == 0) {
      return Z.ZERO;
    }
    final long h = d / 2;
    return s(h).multiply(3).add((d & 1) == 0 ? Z.ZERO : Z.ONE.shiftLeft(Long.bitCount(h)));
  }

  @Override
  public Z next() {
    if (++mN < 3) {
      return Z.valueOf(mN * mN);
    }
    final int k = Long.SIZE - Long.numberOfLeadingZeros(mN - 2);
    final long l = 1L << k;
    final long lowbit = mN & -mN;
    return Z.valueOf(mN / lowbit).multiply(Z.valueOf(l).multiply(Z.valueOf(mN).add(1)).subtract(Z.valueOf(3).pow(k)).add(s(l + 1 - mN)));
  }
}
