package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.a002.A002808;

/**
 * A376198 Least-missing-prime/composite permutation.
 * @author Gregory Morse
 */
public class A376198 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private final A002808 mComposites = new A002808();
  private Z mPrime = mPrimes.next();
  private Z mComposite = mComposites.next();
  private Z mLast = Z.ZERO;
  private boolean mLastPrime = true;

  @Override
  public Z next() {
    if (mLast.isZero()) {
      mLast = Z.ONE;
    } else if (mLastPrime ? mPrime.compareTo(mComposite) < 0 : mLast.equals(mPrime.multiply2())) {
      mLast = mPrime;
      mPrime = mPrimes.next();
      mLastPrime = true;
    } else {
      mLast = mComposite;
      mComposite = mComposites.next();
      mLastPrime = false;
    }
    return mLast;
  }
}
