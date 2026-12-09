package irvine.oeis.a353;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A353709 a(0)=0, a(1)=1; thereafter a(n) = smallest nonnegative integer not among the earlier terms of the sequence such that a(n) and a(n-2) have no common 1-bits in their binary representations and also a(n) and a(n-1) have no common 1-bits in their binary representations.
 * @author Gregory Morse
 */
public class A353709 extends Sequence0 {

  private final HashSet<Z> mUsed = new HashSet<>();
  private Z mOlder = Z.ZERO;
  private Z mPrevious = Z.ZERO;
  private Z mMissing = Z.ZERO;

  Z leastUnused() {
    return mMissing;
  }

  @Override
  public Z next() {
    final Z mask = mOlder.or(mPrevious);
    Z k = mMissing;
    while (true) {
      final int common = k.and(mask).bitLength();
      if (common != 0) {
        // All smaller candidates before the next block still have this bit set.
        k = k.shiftRight(common - 1).add(1).shiftLeft(common - 1);
      } else if (mUsed.add(k)) {
        break;
      } else {
        k = k.add(1);
      }
    }
    mOlder = mPrevious;
    mPrevious = k;
    while (mUsed.remove(mMissing)) {
      mMissing = mMissing.add(1);
    }
    return k;
  }
}
