package irvine.oeis.a061;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A061482 a(1) = 1, a(2) = 2, a(n) = sum of products of previous terms taking n-2 at a time.
 * @author Sean A. Irvine
 */
public class A061482 extends Sequence1 {

  private Z mProduct = Z.ONE;
  private Z mSum = Z.ZERO;
  private int mN = 0;

  @Override
  public Z next() {
    // Update the product and the sum of products omitting one factor.
    final Z t = ++mN <= 2 ? Z.valueOf(mN) : mSum;
    mSum = mSum.multiply(t).add(mProduct);
    mProduct = mProduct.multiply(t);
    return t;
  }
}
