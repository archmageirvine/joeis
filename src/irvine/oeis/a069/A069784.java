package irvine.oeis.a069;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A069784 Numbers m such that gcd(d((m!)^3), d(m!)) = 2^k, i.e., is a power of 2; d = A000005.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A069784 extends FiniteSequence {

  /** Construct the sequence. */
  public A069784() {
    super(1, FINITE, new Z[0]);
    // For m >= 125, Nagura's theorem gives primes in (m/5,m/4] and
    // (m/4,m/3]. Their exponents in m! are 4 and 3, so 5 divides both counts.
    final Fast prime = new Fast();
    for (int m = 1; m < 125; ++m) {
      Z a = Z.ONE;
      Z b = Z.ONE;
      for (long p = 2; p <= m; p = prime.nextPrime(p)) {
        long e = 0;
        for (long q = m / p; q > 0; q /= p) {
          e += q;
        }
        a = a.multiply(e + 1);
        b = b.multiply(3 * e + 1);
      }
      if (a.gcd(b).bitCount() == 1) {
        add(Z.valueOf(m));
      }
    }
  }
}
