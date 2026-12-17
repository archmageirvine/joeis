package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400898 Weight of the wedge-restricted middle cell of Rule 30 at time n.
 * @author Sean A. Irvine
 */
public class A400898 extends Sequence1 {

  // After David L. Condrey, only good for a few terms

  private int mN;
  private Z mX;
  private Z mLimit;
  private Z mCount;

  /** Construct the sequence. */
  public A400898() {
    mN = 0;
    mX = Z.ZERO;
    mLimit = Z.ZERO;
    mCount = Z.ZERO;
  }

  @Override
  public Z next() {
    ++mN;
    mX = Z.ZERO;
    mLimit = Z.ONE.shiftLeft(2L * mN + 1);
    mCount = Z.ZERO;

    while (mX.compareTo(mLimit) < 0) {
      Z x = mX;
      boolean valid = true;
      for (int u = 0; u < mN; ++u) {
        if (x.testBit(2 * mN - u)) {
          valid = false;
          break;
        }
        x = x.shiftLeft(1).xor(x.or(x.shiftRight(1)));
      }
      if (valid && x.testBit(mN)) {
        mCount = mCount.add(1);
      }
      mX = mX.add(2);
    }
    return mCount;
  }
}
