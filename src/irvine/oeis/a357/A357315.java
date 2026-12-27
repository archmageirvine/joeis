package irvine.oeis.a357;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A357315 Numbers m such that for all k &lt; m, at least one of m*k - 1 and m*k + 1 is squarefree.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A357315 extends FiniteSequence {

  private static boolean isSquareFree(final long n, final long[] squares) {
    for (final long s : squares) {
      if (s > n) {
        break;
      }
      if (n % s == 0) {
        return false;
      }
    }
    return true;
  }

  private static boolean is(final long m, final long[] squares) {
    for (long k = 1; k < m; ++k) {
      if (!isSquareFree(m * k - 1, squares) && !isSquareFree(m * k + 1, squares)) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A357315() {
    super(1, FINITE, new Z[0]);
    // Let p < q be the first two primes not dividing m. Solve mk = 1 mod p^2,
    // mk = -1 mod q^2. Taking the smaller of k and -k modulo (pq)^2 shows
    // m <= (pq)^2/2. Also q# divides mpq, so q# < q^6/2. This fails for
    // 23 <= q <= 31 by inspection and thereafter by Bertrand: the next prime
    // r satisfies r^5 < (2q)^5 <= q^6 for q >= 32 (check q = 37 directly).
    final Fast prime = new Fast();
    final int limit = 17 * 17 * 19 * 19 / 2;
    final long[] squares = new long[limit];
    int size = 0;
    for (long p = 2; p <= limit; p = prime.nextPrime(p)) {
      squares[size++] = p * p;
    }
    squares[size] = Long.MAX_VALUE;
    for (long m = 1; m <= limit; ++m) {
      long product = 1;
      int count = 0;
      for (long p = 2; count < 2; p = prime.nextPrime(p)) {
        if (m % p != 0) {
          product *= p;
          ++count;
        }
      }
      if (2 * m <= product * product && is(m, squares)) {
        add(Z.valueOf(m));
      }
    }
  }
}
