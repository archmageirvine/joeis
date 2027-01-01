package irvine.oeis.a202;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A202821 Position of 6^n among 3-smooth numbers A003586.
 * @author Gregory Morse
 */
public class A202821 extends Sequence0 {

  private Z mSix = Z.ONE;
  private Z mThree = Z.ONE;
  private Z mCount = Z.ZERO;
  private long mThrees;

  @Override
  public Z next() {
    // Multiples of 6 are counted by the previous term. Add the
    // powers of 2 and 3, counting 1 only once.
    while (mThree.compareTo(mSix) <= 0) {
      ++mThrees;
      mThree = mThree.multiply(3);
    }
    mCount = mCount.add(mSix.bitLength() + mThrees - 1);
    mSix = mSix.multiply(6);
    return mCount;
  }
}
