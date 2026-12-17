package irvine.oeis.a003;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A003684 Number of n-digit reversible primes (or emirps) with distinct digits.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A003684 extends FiniteSequence {

  private static void count(final Fast primes, final long[] counts, final int used, final long n, final long reverse, final long place, final int length) {
    for (int d = 0; d < 10; ++d) {
      if ((used & (1 << d)) == 0 && (length != 0 || d != 0)) {
        final long m = 10 * n + d;
        final long r = reverse + place * d;
        if (m <= r && primes.isPrime(m) && primes.isPrime(r)) {
          counts[length] += m == r ? 1 : 2;
        }
        // Both outer digits of a multidigit reversible prime are coprime to 10.
        if (length + 1 < counts.length && (length != 0 || ((d & 1) != 0 && d != 5))) {
          count(primes, counts, used | (1 << d), m, r, 10 * place, length + 1);
        }
      }
    }
  }

  /** Construct the sequence. */
  public A003684() {
    super(1, FINITE, new Z[0]);
    final long[] counts = new long[9];
    count(new Fast(), counts, 0, 0, 0, 1, 0);
    for (final long c : counts) {
      add(Z.valueOf(c));
    }
  }
}
