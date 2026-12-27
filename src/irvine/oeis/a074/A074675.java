package irvine.oeis.a074;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A074675 Three-digit distinct-digit primes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A074675 extends FiniteSequence {

  /** Construct the sequence. */
  public A074675() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    for (long p = 101; p < 1000; p = prime.nextPrime(p)) {
      if (Functions.DISTINCT_DIGIT_COUNT.i(p) == 3) {
        add(Z.valueOf(p));
      }
    }
  }
}
