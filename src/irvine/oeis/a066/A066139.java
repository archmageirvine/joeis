package irvine.oeis.a066;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.bumper.Bumper;
import irvine.util.bumper.BumperFactory;

/**
 * A066139 Squares in every base &gt;=3 (involving no carries and no digit apart from 0, 1 and 2).
 * @author Sean A. Irvine
 */
public class A066139 extends Sequence0 {

  private final Bumper mBumper = BumperFactory.leftRange(0, 2);
  private int mN = -1;
  private int[] mCoeff = {};

  // Recover the monic square root from the leading coefficients.
  private boolean isSquare() {
    final int d = mN / 2;
    final Z[] root = new Z[d + 1];
    root[d] = Z.ONE;
    for (int k = 2 * d - 1; k >= 0; --k) {
      Z t = Z.valueOf(mCoeff[k]);
      for (int i = Math.max(0, k - d + 1); i <= Math.min(k, d - 1); ++i) {
        t = t.subtract(root[i].multiply(root[k - i]));
      }
      if (k >= d) {
        if (!t.isEven()) {
          return false;
        }
        root[k - d] = t.divide2();
      } else if (!t.isZero()) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    if (mN == -1) {
      ++mN;
      return Z.ZERO;
    } else if (mN == 0) {
      ++mN;
      return Z.ONE;
    }
    while (true) {
      if (!mBumper.bump(mCoeff)) {
        mN += 2;
        mCoeff = new int[mN];
        mCoeff[mCoeff.length - 1] = 1;
      }
      if (mCoeff[mN - 1] == 1 && isSquare()) {
        Z res = Z.ZERO;
        for (int k = mCoeff.length - 1; k >= 0; --k) {
          res = res.multiply(10).add(mCoeff[k]);
        }
        return res;
      }
    }
  }
}
