package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A125887 a(1) = 1, a(n) = smallest positive number b not among a(1)..a(n-1) and not a multiple of 10 such that the first digit of b = the last digit of a(n-1).
 * @author Gregory Morse
 */
public class A125887 extends Sequence1 {

  private final long[] mLast = new long[10];
  private int mDigit = 0;

  @Override
  public Z next() {
    if (mDigit == 0) {
      mDigit = 1;
      return Z.ONE;
    }
    long k = mLast[mDigit];
    if (k == 0) {
      k = 10L * mDigit;
    } else if (k % 10 == 9) {
      ++k;
      final int place = Functions.DIGIT_LENGTH.i(k - 1);
      final long power = Z.TEN.pow(place - 1).longValueExact();
      if (k == (mDigit + 1) * power) {
        k = Math.multiplyExact(10L * mDigit, power);
      }
    }
    mLast[mDigit] = ++k;
    mDigit = (int) (k % 10);
    return Z.valueOf(k);
  }
}
