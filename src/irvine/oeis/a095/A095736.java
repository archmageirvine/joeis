package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A095736 Numbers with binary weight (A000120) &lt;= 3.
 * @author Gregory Morse
 */
public class A095736 extends Sequence1 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    // Skip the entire suffix below the third most significant set bit.
    while (mN.bitCount() > 3) {
      mN = mN.add(Z.ONE.shiftLeft(mN.getLowestSetBit()));
    }
    return mN;
  }
}
