package irvine.oeis.a233;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A233271
 * @author Gregory Morse
 */
public class A233271 extends Sequence0 {

  private Z mA = Z.NEG_ONE;

  @Override
  public Z next() {
    mA = mA.signum() < 0 ? Z.ZERO : mA.add(1 + mA.bitLength() - mA.bitCount());
    return mA;
  }
}
