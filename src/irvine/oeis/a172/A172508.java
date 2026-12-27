package irvine.oeis.a172;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A172508 Prime numbers such that the differences between any pair of digits is prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A172508 extends FiniteSequence {

  private static boolean is(final Fast primes, final long n) {
    for (long t = n; t != 0; t /= 10) {
      for (long u = t / 10; u != 0; u /= 10) {
        if (!primes.isPrime(Math.abs(t % 10 - u % 10))) {
          return false;
        }
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A172508() {
    super(1, FINITE, new Z[0]);
    // At most two digits of each parity: their difference must be 2.
    final Fast primes = new Fast();
    for (long p = 2; p < 10000; p = primes.nextPrime(p)) {
      if (is(primes, p)) {
        add(Z.valueOf(p));
      }
    }
  }
}
