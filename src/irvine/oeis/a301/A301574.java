package irvine.oeis.a301;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003586;

/**
 * A301574 a(n) = distance from n to nearest 3-smooth number (A003586).
 * @author Gregory Morse
 */
public class A301574 extends Sequence1 {

  private final A003586 mSmooth = new A003586();
  private Z mN = Z.ZERO;
  private Z mLo = Z.ZERO;
  private Z mHi = mSmooth.next();

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mHi.compareTo(mN) < 0) {
      mLo = mHi;
      mHi = mSmooth.next();
    }
    return mHi.subtract(mN).min(mN.subtract(mLo));
  }
}
