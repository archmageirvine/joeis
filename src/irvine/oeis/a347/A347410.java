package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A347410 Numbers with property that when divided by the sum of their digits the quotient and remainder are the same.
 * @author Georg Fischer, Gregory Morse
 */
public class A347410 extends FiniteSequence {

  /** Construct the sequence. */
  public A347410() {
    super(1, FINITE, new Z[0]);
    // If s is the digit sum, then k = q(s+1) with q < s, hence k < (9d)^2 for d digits.
    for (int k = 1; k < 10000; ++k) {
      final int s = Functions.DIGIT_SUM.i(k);
      if (k / s == k % s) {
        add(Z.valueOf(k));
      }
    }
  }
}
