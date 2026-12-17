package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A261213 Odd numbers n such that n^2 = m + (m+1), where both m and m+1 have no repeated digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A261213 extends FiniteSequence {

  /** Construct the sequence. */
  public A261213() {
    super(1, FINITE, new Z[0]);
    for (long n = 1; n * n < 20000000000L; n += 2) {
      final long m = n * n / 2;
      if (Functions.DISTINCT_DIGIT_COUNT.i(m) == Functions.DIGIT_LENGTH.i(m) && Functions.DISTINCT_DIGIT_COUNT.i(m + 1) == Functions.DIGIT_LENGTH.i(m + 1)) {
        add(Z.valueOf(n));
      }
    }
  }
}
