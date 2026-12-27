package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A226465 Numbers n = x0 x1...x9 such that sum of digits (mod 10) - xi == i+1 mod 10.
 * @author Georg Fischer, Gregory Morse
 */
public class A226465 extends FiniteSequence {

  /** Construct the sequence. */
  public A226465() {
    super(1, FINITE, new Z[0]);
    for (int len = 2; len <= 10; ++len) {
      for (int s = 0; s < 10; ++s) {
        // Fixing the digit sum mod 10 determines each digit.
        long n = 0;
        for (int i = 1; i <= len; ++i) {
          n = 10 * n + (s + 10 - i) % 10;
        }
        if (s != 1 && Functions.DIGIT_SUM.i(n) % 10 == s) {
          add(Z.valueOf(n));
        }
      }
    }
  }
}
