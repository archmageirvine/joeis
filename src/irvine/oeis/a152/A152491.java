package irvine.oeis.a152;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A152491 Numbers n such that 1/c = 1/n + 1/S(n). c, n positive integers (A000027(n)), S(n) sum of digits of n (A007953(n)).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A152491 extends FiniteSequence {

  /** Construct the sequence. */
  public A152491() {
    super(1, FINITE, new Z[0]);
    // n+s divides n*s iff n+s divides s^2, so n < s^2 <= (9d)^2.
    // This is impossible for d >= 5 digits.
    for (int n = 1; n < 10000; ++n) {
      final int s = Functions.DIGIT_SUM.i(n);
      if (s * s % (n + s) == 0) {
        add(Z.valueOf(n));
      }
    }
  }
}
