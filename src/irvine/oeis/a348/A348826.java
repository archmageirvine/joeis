package irvine.oeis.a348;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A348826 Numbers k such that the denominator of the harmonic mean of the divisors of k is larger than 2*k.
 * @author Gregory Morse
 */
public class A348826 extends Sequence1 {
  private final Fast mPrime = new Fast();
  private final List<Long> mPrimes = new ArrayList<>(List.of(2L));
  private Iterator<Long> mTerms = Collections.emptyIterator();
  private long mLower = 0;
  private long mUpper = 0;

  private long prime(final int k) {
    while (mPrimes.size() <= k) {
      mPrimes.add(mPrime.nextPrime(mPrimes.get(mPrimes.size() - 1)));
    }
    return mPrimes.get(k);
  }

  private static boolean exceedsFour(final long numerator, final long denominator) {
    final long t = numerator / 4;
    return t > denominator || t == denominator && numerator % 4 != 0;
  }

  private boolean canExceedFour(final long n, final long sigma, final int k) {
    // The longest initial list of available primes maximizes the upper
    // bound product p/(p-1) under the remaining product constraint.
    long budget = mUpper / n;
    long num = sigma;
    long den = n;
    for (int j = k; ; ++j) {
      final long p = prime(j);
      if (p > budget) {
        return exceedsFour(num, den);
      }
      budget /= p;
      num = Math.multiplyExact(num, p);
      den *= p - 1;
    }
  }

  private void findEvenSigma(final List<Long> terms, final long n, final long tau, final long sigma, final int k) {
    // Outside squares and twice squares, sigma and tau are both even.
    // The reduced denominator is then at most sigma/2.
    if (n > mLower && (sigma & 1) == 0 && exceedsFour(sigma, n)
      && A348825.denominator(n, tau, sigma) > Math.multiplyExact(2, n)) {
      terms.add(n);
    }
    final long limit = mUpper / n;
    for (int j = k; ; ++j) {
      final long p = prime(j);
      if (p > limit || !canExceedFour(n, sigma, j)) {
        return;
      }
      long pow = p;
      long sum = Math.addExact(p, 1);
      for (long e = 2; ; ++e) {
        findEvenSigma(terms, n * pow, tau * e, Math.multiplyExact(sigma, sum), j + 1);
        if (pow > limit / p) {
          break;
        }
        pow *= p;
        sum = Math.addExact(sum, pow);
      }
    }
  }

  private void addOddSigma(final List<Long> terms, final long n, final FactorSequence fs) {
    final long sigma = fs.sigma().longValueExact();
    final long bound = Math.multiplyExact(n, 2);
    if (sigma > bound && A348825.denominator(n, fs.sigma0AsLong(), sigma) > bound) {
      terms.add(n);
    }
  }

  private void findOddSigma(final List<Long> terms) {
    final long root = Functions.SQRT.l(mUpper);
    for (long m = Functions.SQRT.l(mLower / 2) + 1; m <= root; ++m) {
      final long n = m * m;
      final boolean doubled = n <= mUpper / 2 && 2 * n > mLower;
      if (n > mLower || doubled) {
        final FactorSequence fs = new FactorSequence(Jaguar.factor(m)).square();
        if (n > mLower) {
          addOddSigma(terms, n, fs);
        }
        if (doubled) {
          fs.add(Z.TWO, FactorSequence.PRIME, 1);
          addOddSigma(terms, 2 * n, fs);
        }
      }
    }
  }

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      mLower = mUpper;
      mUpper = mUpper == 0 ? 256 : Math.multiplyExact(mUpper, 2);
      final List<Long> terms = new ArrayList<>();
      findOddSigma(terms);
      findEvenSigma(terms, 1, 1, 1, 0);
      Collections.sort(terms);
      mTerms = terms.iterator();
    }
    return Z.valueOf(mTerms.next());
  }
}
