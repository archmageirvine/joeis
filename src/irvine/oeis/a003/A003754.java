package irvine.oeis.a003;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A003754 Numbers with no adjacent 0's in binary expansion.
 * @author Sean A. Irvine
 */
public class A003754 extends Sequence1 {
  private Z mN = null;

  static Z successor(final Z n) {
    final int k = n.add(1).getLowestSetBit();
    // The least possible suffix alternates 0 and 1, starting with 0.
    final Z bit = Z.ONE.shiftLeft(k);
    return n.shiftRight(k).shiftLeft(k).add(bit).add(bit.divide(3));
  }

  @Override
  public Z next() {
    mN = mN == null ? Z.ZERO : successor(mN);
    return mN;
  }
}
