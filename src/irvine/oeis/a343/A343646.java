package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A343646 a(0) = 0, and for any n &gt; 0 such that F(k) &lt;= n &lt; F(k+1) for some k &gt; 1, a(n) = F(k) + a(F(k+1) - n - 1) (where F(k) = A000045(k) is the k-th Fibonacci number).
 * @author Gregory Morse
 */
public class A343646 extends Sequence0 {

  private Z mN = Z.NEG_ONE;
  private Z mLo = Z.ONE;
  private Z mHi = Z.TWO;

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.equals(mHi)) {
      mHi = mHi.add(mLo);
      mLo = mN;
    }
    Z n = mN;
    Z lo = mLo;
    Z hi = mHi;
    Z res = Z.ZERO;
    while (!n.isZero()) {
      if (n.compareTo(lo) >= 0) {
        res = res.add(lo);
        n = hi.subtract(n).subtract(1);
      }
      final Z t = hi.subtract(lo);
      hi = lo;
      lo = t;
    }
    return res;
  }
}
