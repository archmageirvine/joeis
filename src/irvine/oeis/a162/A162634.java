package irvine.oeis.a162;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A162634 Numerators of fractions with denominators A000215(n) approximating the Thue-Morse constant.
 * @author Gregory Morse
 */
public class A162634 extends Sequence0 {

  private Z mValue = Z.ONE;
  private int mWidth = 1;

  @Override
  public Z next() {
    final Z res = mValue;
    mValue = mValue.shiftLeft(mWidth).subtract(mValue).add(1);
    mWidth = Math.multiplyExact(mWidth, 2);
    return res;
  }
}
