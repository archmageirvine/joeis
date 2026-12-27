package irvine.oeis.a066;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A066094 Type D Eulerian triangle.
 * @author Sean A. Irvine
 */
public class A066094 extends Sequence0 {

  private int mN = -1;
  private int mM = 0;

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    if (mM == 0 || mM == mN) {
      return Z.ONE;
    }
    // Expand 1/(1-x*exp(2*(1-x)*z)) geometrically, then extract z^n/n!.
    Z sum = Z.ZERO;
    for (int j = 0; j <= mM; ++j) {
      final Z odd = Z.valueOf(2L * j + 1).pow(mN).multiply(Binomial.binomial(mN + 1, mM - j));
      final Z even = Z.valueOf(2L * j).pow(mN - 1).multiply(Binomial.binomial(mN, mM - j)).multiply(mN);
      sum = sum.signedAdd(((mM - j) & 1) == 0, odd.subtract(even));
    }
    return sum;
  }
}
