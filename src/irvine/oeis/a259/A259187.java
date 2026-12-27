package irvine.oeis.a259;

import irvine.factor.prime.Fast;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A259187 Primes p such that both p and p^2 are distinct-digit numbers.
 * @author Georg Fischer, Gregory Morse
 */
public class A259187 extends FiniteSequence {

  A259187(final boolean cube) {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    // The square must have at most ten digits.
    for (long p = 2; p < 100000; p = prime.nextPrime(p)) {
      if (Predicates.DISTINCT_DIGITS.is(p) && Predicates.DISTINCT_DIGITS.is(p * p)
        && (!cube || Predicates.DISTINCT_DIGITS.is(p * p * p))) {
        add(Z.valueOf(p));
      }
    }
  }

  /** Construct the sequence. */
  public A259187() {
    this(false);
  }
}
