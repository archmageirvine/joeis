package irvine.oeis.a162;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A162950 Primes whose square contains no repeated digit.
 * @author Georg Fischer, Gregory Morse
 */
public class A162950 extends FiniteSequence {

  /** Construct the sequence. */
  public A162950() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    for (long p = 2; p < 100000; p = prime.nextPrime(p)) {
      if (Functions.DISTINCT_DIGIT_COUNT.i(p * p) == Functions.DIGIT_LENGTH.i(p * p)) {
        add(Z.valueOf(p));
      }
    }
  }
}
