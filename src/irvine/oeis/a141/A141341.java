package irvine.oeis.a141;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A141341 Totally Goldbach numbers: Positive integers k such that for all primes p &lt; k-1 with p not dividing k, k-p is prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A141341 extends FiniteSequence {

  /** Construct the sequence. */
  public A141341() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    for (final Z n : new A141340().getInitTerms()) {
      final long k = n.longValueExact();
      long p = 2;
      while (p < k - 1 && (k % p == 0 || prime.isPrime(k - p))) {
        p = prime.nextPrime(p);
      }
      if (p >= k - 1) {
        add(n);
      }
    }
  }
}
