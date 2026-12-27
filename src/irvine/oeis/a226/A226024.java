package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A226024 Integers k such that (sum of digits of 10234*k) = k.
 * @author Georg Fischer, Gregory Morse
 */
public class A226024 extends FiniteSequence {

  /** Construct the sequence. */
  public A226024() {
    super(1, FINITE, new Z[0]);
    // For d >= 3 digits, 9(d+5) < 10^(d-1).
    for (int k = 1; k < 100; ++k) {
      if (Functions.DIGIT_SUM.i(10234 * k) == k) {
        add(Z.valueOf(k));
      }
    }
  }
}
