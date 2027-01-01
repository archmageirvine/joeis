package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A096067 Number of 3-smooth numbers between successive numbers that are powers of 2 or of 3.
 * @author Gregory Morse
 */
public class A096067 extends Sequence1 {

  private Z mTwo = Z.TWO;
  private Z mThree = Z.THREE;
  private Z mRankTwo = Z.ONE;
  private Z mRankThree = Z.ONE;
  private Z mPrev = Z.ONE;
  private long mTwos = 1;
  private long mThrees = 1;

  @Override
  public Z next() {
    final Z prev = mPrev;
    // At 2^i the even terms are twice those up to 2^(i-1).
    // Only the powers of 3 remain. Interchange 2 and 3 at 3^j.
    if (mTwo.compareTo(mThree) < 0) {
      mRankTwo = mRankTwo.add(mThrees);
      mPrev = mRankTwo;
      mTwo = mTwo.multiply2();
      ++mTwos;
    } else {
      mRankThree = mRankThree.add(mTwos);
      mPrev = mRankThree;
      mThree = mThree.multiply(3);
      ++mThrees;
    }
    return mPrev.subtract(prev).subtract(1);
  }
}
