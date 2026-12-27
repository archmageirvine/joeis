package irvine.oeis.a307;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A307345 Numbers k such that every prime p &lt;= sqrt(k) divides k*(k-1).
 * @author Georg Fischer, Gregory Morse
 */
public class A307345 extends FiniteSequence {

  /** Construct the sequence. */
  public A307345() {
    super(1, FINITE, new Z[0]);
    // For p >= 23 prime, p# > (2p)^4 by induction using Bertrand's postulate.
    // Taking p the largest prime <= sqrt(k) then gives p# > k^2.
    final Fast prime = new Fast();
    for (int k = 1; k < 23 * 23; ++k) {
      long p = 2;
      while (p * p <= k && k * (k - 1) % p == 0) {
        p = prime.nextPrime(p);
      }
      if (p * p > k) {
        add(Z.valueOf(k));
      }
    }
  }
}
