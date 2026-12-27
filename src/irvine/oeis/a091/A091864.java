package irvine.oeis.a091;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A091864 Positive integers n such that Sum_{p&lt;=pi(n)} p = n, where pi(x) denotes the number of primes not exceeding x and the summation is over primes p.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A091864 extends FiniteSequence {

  /** Construct the sequence. */
  public A091864() {
    super(1, FINITE, new Z[0]);
    // With m = pi(n) >= 10000, Rosser-Schoenfeld bounds give
    // sum(p <= m) > m^2/(2 log^2 m) > 2(m+1) log(m+1) > n.
    final Fast prime = new Fast();
    long sum = 0;
    long p = 2;
    for (int m = 1; m < 10000; ++m) {
      if (prime.isPrime(m)) {
        sum += m;
      }
      final long q = prime.nextPrime(p);
      if (sum >= p && sum < q) {
        add(Z.valueOf(sum));
      }
      p = q;
    }
  }
}
