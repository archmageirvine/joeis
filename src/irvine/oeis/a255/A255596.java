package irvine.oeis.a255;

import irvine.factor.prime.Fast;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A255596 Distinct-digit primes that are the concatenation of m and prime(m) for some number m.
 * @author Georg Fischer, Gregory Morse
 */
public class A255596 extends FiniteSequence {

  /**
   * Concatenate m and prime(m) and select numbers with distinct digits.
   * @param reverse put the prime first
   * @param primesOnly require the result to be prime
   */
  protected A255596(final boolean reverse, final boolean primesOnly) {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    long p = 1;
    for (long m = 1; ; ++m) {
      p = prime.nextPrime(p);
      final String digits = reverse ? Long.toString(p) + m : Long.toString(m) + p;
      if (digits.length() > 10) {
        break;
      }
      final long n = Long.parseLong(digits);
      if (Predicates.DISTINCT_DIGITS.is(n) && (!primesOnly || prime.isPrime(n))) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A255596() {
    this(false, true);
  }
}
