package irvine.oeis.a233;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A233271 a(0)=0; thereafter a(n+1) = a(n) + 1 + number of 0's in binary representation of a(n), counted with A080791.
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
