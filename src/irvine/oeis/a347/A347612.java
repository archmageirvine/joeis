package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A347612 Semiprimes formed from single-digits primes only, each used at most once.
 * @author Georg Fischer, Gregory Morse
 */
public class A347612 extends FiniteSequence {

  /** Construct the sequence. */
  public A347612() {
    super(1, FINITE, new Z[0]);
    for (int k = 2; k <= 7532; ++k) {
      if (Integer.toString(k).matches("[2357]+") && Functions.DISTINCT_DIGIT_COUNT.i(k) == Functions.DIGIT_LENGTH.i(k) && Functions.BIG_OMEGA.i(k) == 2) {
        add(Z.valueOf(k));
      }
    }
  }
}
