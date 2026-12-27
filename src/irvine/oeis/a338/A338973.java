package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A338973 Possible number of digits in a factorial.
 * @author Gregory Morse
 */
public class A338973 extends Sequence1 {

  private long mN = 0;
  private int mDigits = 0;
  private Z mFactorial = Z.ONE;

  @Override
  public Z next() {
    int digits;
    do {
      mFactorial = mFactorial.multiply(++mN);
      digits = Functions.DIGIT_LENGTH.i(10, mFactorial);
    } while (digits == mDigits);
    mDigits = digits;
    return Z.valueOf(digits);
  }
}
