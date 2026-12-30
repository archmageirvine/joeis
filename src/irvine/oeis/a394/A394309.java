package irvine.oeis.a394;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a089.A089732;

/**
 * A394309 Number of peakless Motzkin paths of length n with up steps in n colors.
 * @author Gregory Morse
 */
public class A394309 extends Sequence0 {

  private final A089732 mPaths = new A089732();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = (mN - 1) / 2; k >= 0; --k) {
      sum = sum.multiply(mN).add(mPaths.a(mN, k));
    }
    return sum;
  }
}
