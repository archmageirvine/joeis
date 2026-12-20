package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A001679 Number of series-reduced rooted trees with n nodes.
 * @author Sean A. Irvine
 */
public class A001679 extends Sequence0 {

  private final A001678 mPlanted = new A001678();
  private int mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    Z pairs = (mN & 1) == 0 ? mPlanted.a(mN / 2) : Z.ZERO;
    for (int k = 2; k <= mN - 2; ++k) {
      pairs = pairs.add(mPlanted.a(k).multiply(mPlanted.a(mN - k)));
    }
    return mPlanted.a(mN).add(mPlanted.a(mN - 1)).subtract(pairs.divide2());
  }
}
