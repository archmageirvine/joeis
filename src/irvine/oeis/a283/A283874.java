package irvine.oeis.a283;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A283874 The Pierce expansion of the number Sum_{k&gt;=1} 1/3^((2^k) - 1).
 * @author Gregory Morse
 */
public class A283874 extends Sequence0 {

  private Z mPower = null;
  private boolean mAdd = false;

  @Override
  public Z next() {
    if (mPower == null) {
      mPower = Z.THREE;
      return Z.TWO;
    }
    mAdd = !mAdd;
    if (mAdd) {
      return mPower;
    }
    final Z t = mPower.add(1);
    mPower = mPower.square();
    return t;
  }
}
