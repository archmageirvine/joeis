package irvine.oeis.a022;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A022159 First row of spectral array W(sqrt(3)).
 * @author Sean A. Irvine
 */
public class A022159 extends Sequence0 {

  private static final CR SQRT3 = CR.THREE.sqrt();

  protected CR h() {
    return SQRT3;
  }

  private int mN = -1;
  private Z mOdd;
  private CR mComplement;

  @Override
  public Z next() {
    if (++mN == 0) {
      // By Beatty's theorem, the complementary sequence has slope h/(h-1).
      mComplement = h().divide(h().subtract(CR.ONE));
      mOdd = h().floor();
      return mOdd.square();
    }
    if ((mN & 1) == 0) {
      return h().multiply(mOdd).floor();
    }
    mOdd = mComplement.multiply(mOdd).floor();
    return mOdd;
  }
}
