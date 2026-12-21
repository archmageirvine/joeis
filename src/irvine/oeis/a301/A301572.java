package irvine.oeis.a301;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a003.A003714;

/**
 * A301572 a(n) = distance from n to nearest Fibbinary number (A003714).
 * @author Gregory Morse
 */
public class A301572 extends Sequence0 {

  private final A003714 mFibbinary = new A003714();
  private Z mN = Z.NEG_ONE;
  private Z mLower = Z.ZERO;
  private Z mUpper = mFibbinary.next();

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mUpper.compareTo(mN) < 0) {
      mLower = mUpper;
      mUpper = mFibbinary.next();
    }
    return mN.subtract(mLower).min(mUpper.subtract(mN));
  }
}
