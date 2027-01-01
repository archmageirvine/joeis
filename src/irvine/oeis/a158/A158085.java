package irvine.oeis.a158;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a071.A071649;

/**
 * A158085 Starting at a(1)=2, a(n) is the smallest prime larger than a(n-1) such that the sum of odd digits of a(n) is not smaller than the sum of odd digits of a(n-1).
 * @author Gregory Morse
 */
public class A158085 extends A000040 {

  private final A071649 mOddSum = new A071649();
  private Z mBest = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      final Z p = super.next();
      final Z sum = mOddSum.a(p);
      if (sum.compareTo(mBest) >= 0) {
        mBest = sum;
        return p;
      }
    }
  }
}
