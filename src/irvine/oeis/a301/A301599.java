package irvine.oeis.a301;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A301599 Numbers k at which the ratio r(k) = (k-th prime) / (average of first k primes) reaches a record high.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A301599 extends FiniteSequence {

  /** Construct the sequence. */
  public A301599() {
    super(1, FINITE, new int[0]);
    // For n >= 100000 put L = log n + log log n. The standard nth-prime
    // bounds give p_n < nL and, for sqrt(n) <= k <= n,
    // p_k > k(L - 1 + (1 + 2/log n) log(k/n)).
    // Integrating the increasing lower bound from sqrt(n) to n gives
    // sum(p_k) > n^2/2 (L - 1.5 - 1/log n - L/n), hence r(n) < 2.27.
    final Fast prime = new Fast();
    long p = 1;
    long sum = 0;
    long num = 0;
    long den = 1;
    for (int n = 1; n < 100000; ++n) {
      p = prime.nextPrime(p);
      sum += p;
      if (n * p * den > num * sum) {
        num = n * p;
        den = sum;
        add(Z.valueOf(n));
      }
    }
  }
}
