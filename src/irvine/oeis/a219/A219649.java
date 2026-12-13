package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.Sequence0;

/**
 * A219649 Irregular table, where row n (n &gt;= 0) starts with n, the next term is A219641(n), and the successive terms are obtained by repeatedly subtracting the number of 1's in the previous term's Zeckendorf expansion, until zero is reached, after which the next row starts with one larger n.
 * @author Gregory Morse
 */
public class A219649 extends Sequence0 {

  private Z mN = Z.NEG_ONE;
  private Z mCurrent = null;

  @Override
  public Z next() {
    if (mCurrent == null || mCurrent.isZero()) {
      mN = mN.add(1);
      mCurrent = mN;
    } else {
      mCurrent = mCurrent.subtract(Zeckendorf.encode(mCurrent).bitCount());
    }
    return mCurrent;
  }
}
