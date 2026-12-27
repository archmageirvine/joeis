package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitSetRows;

/**
 * A309007 Largest k such that n^k has distinct digits in base 10 (for n&gt;1).
 * @author Gregory Morse
 */
public class A309007 extends LambdaSequence {

  /** Construct the sequence. */
  public A309007() {
    super(2, n -> {
      final Z base = Z.valueOf(n);
      Z power = Z.ONE;
      long k = 0;
      long best = 0;
      while (true) {
        power = power.multiply(base);
        final int digits = Functions.DIGIT_LENGTH.i(10, power);
        if (digits > 10) {
          return Z.valueOf(best);
        }
        ++k;
        if (Integer.bitCount(DigitSetRows.mask(power)) == digits) {
          best = k;
        }
      }
    });
  }
}
