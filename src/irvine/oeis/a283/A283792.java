package irvine.oeis.a283;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A283792 Primes of the form (p^2 + q^2) / 2 such that (p^2 - q^2) / 24 is prime, where primes p &gt; q &gt; 3.
 * @author Georg Fischer, Gregory Morse
 */
public class A283792 extends FiniteSequence {

  /** Construct the sequence. */
  public A283792() {
    super(1, FINITE, new Z[0]);
    // Modulo 5 one of q and (p^2-q^2)/24 must equal 5.
    // In the latter case p+q <= 60. For q=5, (p-5)/2 divides
    // 6 times a prime and is smaller than (p+5)/2, so (p-5)/2 <= 6.
    final Fast prime = new Fast();
    final TreeSet<Long> values = new TreeSet<>();
    for (long p = 7; p <= 60; p = prime.nextPrime(p)) {
      for (long q = 5; q < p; q = prime.nextPrime(q)) {
        final long n = (p * p + q * q) / 2;
        if (prime.isPrime(n) && prime.isPrime((p * p - q * q) / 24)) {
          values.add(n);
        }
      }
    }
    for (final long n : values) {
      add(Z.valueOf(n));
    }
  }
}
