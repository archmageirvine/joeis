package irvine.oeis.a098;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A098548 a(n) = n if n &lt;= 3, otherwise the smallest number &gt; a(n-1) having at least one common factor with a(n-2) but none with a(n-1).
 * @author Gregory Morse
 */
public class A098548 extends Sequence1 {

  private Z mPrevious = Z.ZERO;
  private Z mOlder = Z.ZERO;

  @Override
  public Z next() {
    Z k = mPrevious.add(1);
    if (k.compareTo(Z.THREE) > 0) {
      while (k.gcd(mOlder).isOne() || !k.gcd(mPrevious).isOne()) {
        k = k.add(1);
      }
    }
    mOlder = mPrevious;
    mPrevious = k;
    return k;
  }
}
