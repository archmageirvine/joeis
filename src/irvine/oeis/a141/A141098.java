package irvine.oeis.a141;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A141098 Even numbers not representable as the sum of two coprime composite numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A141098 extends FiniteSequence {

  /** Construct the sequence. */
  public A141098() {
    super(1, FINITE, new Z[0]);
    // For r = omega(n), let p and q be the first two primes not dividing n.
    // Inclusion-exclusion counts coprime a = 0 mod p, a = n mod q in
    // [2p,n-2q] with lower bound (n-2p-2q)/(pq(r+1)) - 2^r.
    // This is positive beyond 150000 (use primorial(r) for r >= 7).
    final Fast primes = new Fast();
    for (int n = 2; n <= 150000; n += 2) {
      int a = 9;
      while (2 * a <= n && (primes.isPrime(a) || primes.isPrime(n - a) || Functions.GCD.i(a, n) != 1)) {
        a += 2;
      }
      if (2 * a > n) {
        add(Z.valueOf(n));
      }
    }
  }
}
