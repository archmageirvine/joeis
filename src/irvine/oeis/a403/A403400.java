package irvine.oeis.a403;

import irvine.math.z.Z;

/**
 * A403400 allocated for Selvakumar Subramanian.
 * @author Sean A. Irvine
 */
public class A403400 extends A403398 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z res = Z.ONE;
    for (long k = 0; k < mN; ++k) {
      final Z t = super.next();
      if (t.isOdd()) {
        res = t;
      }
    }
    return res;
  }
}
