package irvine.oeis.a247;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A247077 Composite numbers for which the harmonic mean of proper divisors is an integer.
 * @author Georg Fischer
 */
public class A247077 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Long> mTerms = new TreeSet<>();
  private long mLimit = 1;

  private void search(final long m, final long sigma, final long tau, final long last) {
    final long bound = mLimit / m;
    if (m > 1) {
      // For n = m*p with p > last, the mean h = q*p/(sigma*(p+1)-1).
      // Solve for p instead of scanning primes. As h decreases, so does p.
      final long q = Math.multiplyExact(m, 2 * tau - 1);
      for (long h = (q - 1) / sigma; h > 0; --h) {
        final long num = h * (sigma - 1);
        final long den = q - h * sigma;
        final long p = num / den;
        if (p <= last || p <= bound / 8) {
          break;
        }
        if (p <= bound && num % den == 0 && mPrime.isPrime(p)) {
          mTerms.add(m * p);
        }
      }
    }
    // A repeated largest prime or a prime followed by a larger one requires p^2 <= bound.
    for (long p = mPrime.nextPrime(last); p <= bound / p; p = mPrime.nextPrime(p)) {
      long n = m;
      long sum = 1;
      for (long e = 1; n <= mLimit / p; ++e) {
        n *= p;
        sum = Math.addExact(Math.multiplyExact(sum, p), 1);
        final long s = Math.multiplyExact(sigma, sum);
        final long t = tau * (e + 1);
        if (e > 1 && n > mLimit / 8 && Math.multiplyExact(n, t - 1) % (s - 1) == 0) {
          mTerms.add(n);
        }
        if (n <= mLimit / p) {
          search(n, s, t, p);
        }
      }
    }
  }

  @Override
  public Z next() {
    while (mTerms.isEmpty()) {
      mLimit = Math.multiplyExact(mLimit, 8);
      search(1, 1, 1, 1);
    }
    return Z.valueOf(mTerms.pollFirst());
  }
}
