package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A243109 a(n) is the largest number smaller than n and having the same Hamming weight as n, or n if no such number exist.
 * @author Gregory Morse
 */
public class A243109 extends Sequence0 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    final int ones = mN.add(1).getLowestSetBit();
    final Z high = mN.shiftRight(ones);
    if (high.isZero()) {
      return mN;
    }
    // Clear the lowest movable one and pack the remaining ones just below it.
    final int zeros = high.getLowestSetBit();
    return high.shiftRight(zeros + 1).shiftLeft(zeros + ones + 1)
      .add(Z.ONE.shiftLeft(ones + 1).subtract(1).shiftLeft(zeros - 1));
  }
}
