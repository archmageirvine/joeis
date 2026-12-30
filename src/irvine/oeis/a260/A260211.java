package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A260211 Irregular triangle read by rows, T(n,k) is the decimal number conversion from an n-bit symmetric binary table arranged in ascending order for n &gt; 1.
 * @author Gregory Morse
 */
public class A260211 extends Sequence1 {

  private int mN = 0;
  private Z mK = Z.ONE;

  @Override
  public Z next() {
    if (mK.bitLength() > (mN + 1) / 2) {
      ++mN;
      mK = Z.ZERO;
    }
    Z t = mK;
    for (int j = mN & 1; j < (mN + 1) / 2; ++j) {
      t = t.multiply2().add(mK.testBit(j) ? 1 : 0);
    }
    mK = mK.add(1);
    return t;
  }
}
