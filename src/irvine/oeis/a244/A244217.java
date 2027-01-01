package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A244217 Numbers k less than twice the largest Catalan number that is less than or equal to k.
 * @author Gregory Morse
 */
public class A244217 extends Sequence1 {

  private int mK = 1;
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.equals(Functions.CATALAN.z(mK).multiply2())) {
      mN = Functions.CATALAN.z(++mK);
    }
    return mN;
  }
}
