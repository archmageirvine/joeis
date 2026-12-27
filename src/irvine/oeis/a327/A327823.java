package irvine.oeis.a327;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A327823 Odd integers m such that every odd integer k with 1 &lt; k &lt; m and gcd(k,m) = 1 is prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A327823 extends FiniteSequence {

  /** Construct the sequence. */
  public A327823() {
    super(1, FINITE, new int[0]);
    // For the least odd prime p not dividing m we need m < p^2.
    // Once the odd primorial exceeds p^2 it stays ahead by Bertrand's postulate.
    final Fast prime = new Fast();
    final TreeSet<Long> terms = new TreeSet<>();
    long product = 1;
    for (long p = 3; product < p * p; p = prime.nextPrime(p)) {
      for (long m = product; m < p * p; m += 2 * product) {
        if (m % p != 0) {
          terms.add(m);
        }
      }
      product *= p;
    }
    for (final long m : terms) {
      add(Z.valueOf(m));
    }
  }
}
