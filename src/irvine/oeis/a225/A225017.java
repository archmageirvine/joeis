package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A225017 Odd part of digit sum of 5^n divided by maximal possible power of 5.
 * @author Gregory Morse
 */
public class A225017 extends Sequence0 {

  private Z mPower = Z.ONE;

  @Override
  public Z next() {
    long n = Functions.DIGIT_SUM.l(mPower);
    mPower = mPower.multiply(5);
    while ((n & 1) == 0) {
      n /= 2;
    }
    while (n % 5 == 0) {
      n /= 5;
    }
    return Z.valueOf(n);
  }
}
