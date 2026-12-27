package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.a000.A000204;

/**
 * A352717 Greatest Lucas number that does not exceed n.
 * @author Gregory Morse
 */
public class A352717 extends A000204 {

  private Z mN = Z.ZERO;
  private Z mCurrent;
  private Z mNext = super.next();

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.equals(mNext)) {
      mCurrent = mNext;
      mNext = super.next();
    }
    return mCurrent;
  }
}
