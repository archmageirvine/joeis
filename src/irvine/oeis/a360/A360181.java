package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.DecimalDigitParity;

/**
 * A360181 Numbers k such that the number of odd digits in k! is greater than or equal to the number of even digits.
 * @author Gregory Morse
 */
public class A360181 extends Sequence1 {

  private long mN = -1;
  private Z mFactorial = Z.ONE;

  @Override
  public Z next() {
    do {
      if (++mN > 1) {
        mFactorial = mFactorial.multiply(mN);
      }
    } while (DecimalDigitParity.countDifference(mFactorial) < 0);
    return Z.valueOf(mN);
  }
}
