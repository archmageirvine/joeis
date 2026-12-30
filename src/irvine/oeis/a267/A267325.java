package irvine.oeis.a267;

import java.math.BigInteger;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A267325 Next n digits of sqrt(2).
 * @author Gregory Morse
 */
public class A267325 extends Sequence1 {

  private int mN = 0;
  private int mPos = 0;
  private String mDigits = "";

  @Override
  public Z next() {
    final int end = mPos + ++mN;
    if (end > mDigits.length()) {
      // The integer square root of 2 * 10^(2k) gives k+1 digits without rounding.
      final int k = Math.max(end, 2 * mDigits.length());
      mDigits = BigInteger.TEN.pow(2 * k).shiftLeft(1).sqrt().toString();
    }
    final Z t = new Z(mDigits.substring(mPos, end));
    mPos = end;
    return t;
  }
}
