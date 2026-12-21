package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A100724 Prime numbers whose binary representations are split into at most 3 runs.
 * @author Gregory Morse
 */
public class A100724 extends Sequence1 {

  private int mLength = 2;
  private int mLeading = 1;
  private int mTrailing = 1;
  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.TWO;
    }
    while (true) {
      final Z candidate;
      if (mLeading + mTrailing < mLength) {
        // With the top and bottom runs fixed, all the other bits are zero.
        candidate = Z.ONE.shiftLeft(mLeading).subtract(1).shiftLeft(mLength - mLeading)
          .add(Z.ONE.shiftLeft(mTrailing).subtract(1));
        if (++mTrailing >= mLength - mLeading) {
          mTrailing = 1;
          ++mLeading;
        }
      } else {
        candidate = Z.ONE.shiftLeft(mLength).subtract(1);
        ++mLength;
        mLeading = 1;
        mTrailing = 1;
      }
      if (candidate.isProbablePrime()) {
        return candidate;
      }
    }
  }
}
