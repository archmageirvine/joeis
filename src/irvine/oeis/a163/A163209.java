package irvine.oeis.a163;

import irvine.factor.prime.Fast;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A163209 Catalan pseudoprimes: odd composite integers n=2*m+1 satisfying A000108(m) == (-1)^m * 2 (mod n).
 * @author Georg Fischer
 */
public class A163209 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mN = 7;

  private boolean matches(final long n, final long modulus) {
    final long m = n / 2;
    return Binomial.binomial(n - 1, m, Z.valueOf(modulus)).longValueExact() == ((m & 1) == 0 ? 1 : modulus - 1);
  }

  private boolean is(final long n) {
    long r = n;
    boolean squareFree = true;
    for (long p = 3; p <= r / p; p = mPrime.nextPrime(p)) {
      if (r % p == 0) {
        // For n = p^2 only multiples of p contribute to the signed
        // binomial product modulo p^2, so the upper index reduces to p-1.
        if (p * p == n) {
          return matches(p, n);
        }
        // Lucas: the low digit contributes the sign (-1)^((p-1)/2).
        if (!matches(n / p, p)) {
          return false;
        }
        r /= p;
        while (r % p == 0) {
          squareFree = false;
          r /= p;
        }
      }
    }
    return r != n && (r == 1 || matches(n / r, r)) && (squareFree || matches(n, n));
  }

  @Override
  public Z next() {
    do {
      mN += 2;
    } while (!is(mN));
    return Z.valueOf(mN);
  }
}
