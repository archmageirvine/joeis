package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402820 allocated for Antti Karttunen.
 * @author Gregory Morse
 */
public class A402820 extends Sequence0 {

  private Z mN = Z.NEG_ONE;

  static Z excess(final Z n) {
    final int h = (n.bitLength() + 1) / 2;
    return Z.valueOf(h - 2L * n.and(Z.ONE.shiftLeft(h).subtract(1)).bitCount());
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return excess(mN);
  }
}
