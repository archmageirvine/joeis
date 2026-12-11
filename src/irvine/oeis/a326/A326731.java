package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A326731 a(0) = 0; for n &gt;= 1, a(n) = result of inverting s-th bit (from left) in n, where s is the number of ones in the binary representation of n.
 * @author Gregory Morse
 */
public class A326731 extends Sequence0 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    return mN.isZero() ? Z.ZERO : mN.flipBit(mN.bitLength() - mN.bitCount());
  }
}
