package irvine.oeis.a160;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A160465 First left hand column of the Eta triangle A160464.
 * @author Gregory Morse
 */
public class A160465 extends Sequence2 {

  private final A160473 mP = new A160473();
  private int mN = 1;
  private Z mA = Z.ZERO;

  @Override
  public Z next() {
    ++mN;
    mA = mA.multiply((mN - 1L) * (mN - 1)).multiply(Integer.bitCount(mN - 1) == 1 ? 2 : 1).subtract(mP.next().divide((mN - 1L) * (2L * mN - 1)));
    return mA;
  }
}
