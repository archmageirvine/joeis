package irvine.oeis.a233;

import irvine.math.z.Z;
import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.Sequence1;

/**
 * A233571 In balanced ternary notation, reverse digits of a(n) equals to -a(n).
 * @author Gregory Morse
 */
public class A233571 extends Sequence1 {

  private Z mHead = Z.ZERO;
  private Z mPower = Z.THREE;
  private boolean mCenter = false;

  @Override
  public Z next() {
    if (mHead.isZero()) {
      mHead = Z.ONE;
      return Z.ZERO;
    }
    final String head = BalancedTernaryCode.encode(mHead).toString(3);
    final StringBuilder code = new StringBuilder(head);
    if (mCenter) {
      code.append('0');
    }
    for (int k = head.length() - 1; k >= 0; --k) {
      final char d = head.charAt(k);
      code.append(d == '0' ? '0' : d == '1' ? '2' : '1');
    }
    mHead = mHead.add(1);
    if (mHead.multiply2().compareTo(mPower) > 0) {
      if (mCenter) {
        mPower = mPower.multiply(3);
      }
      mCenter = !mCenter;
      mHead = mPower.divide(3).add(1).divide2();
    }
    return BalancedTernaryCode.decode(new Z(code.toString(), 3));
  }
}
