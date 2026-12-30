package irvine.oeis.a110;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A110493 Largest prime p such that p^2 divides binomial(2n,n), or 0 if binomial(2n,n) is squarefree.
 * @author Gregory Morse
 */
public class A110493 extends Sequence0 {

  private static final Fast PRIME = new Fast();
  private long mN = -1;

  /**
   * Find a prime whose square divides a binomial coefficient.
   * @param n row
   * @param k column
   * @param largest whether to return the largest such prime
   * @return the requested prime, or zero if the coefficient is squarefree
   */
  public static long squareDivisor(final long n, final long k, final boolean largest) {
    long res = 0;
    for (long p = 2; p <= n / p; p = PRIME.nextPrime(p)) {
      // Kummer: two borrows in base p suffice.
      boolean borrow = false;
      for (long q = p; q <= n; q *= p) {
        if (k % q > n % q) {
          if (borrow) {
            if (!largest) {
              return p;
            }
            res = p;
            break;
          }
          borrow = true;
        }
        if (q > n / p) {
          break;
        }
      }
    }
    return res;
  }

  @Override
  public Z next() {
    ++mN;
    return Z.valueOf(squareDivisor(2 * mN, mN, true));
  }
}
