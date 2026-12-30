package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;

/**
 * Least integer with a prescribed lower bound on its abundancy, excluding an initial segment of the primes.
 * @author Gregory Morse
 */
public final class RoughAbundancy {

  private final List<Long> mPrimes = new ArrayList<>();
  private final long mTarget;
  private final boolean mStrict;
  private Z mBest;

  private RoughAbundancy(final long target, final boolean strict) {
    mTarget = target;
    mStrict = strict;
  }

  private boolean enough(final Z n, final Z sigma) {
    return sigma.compareTo(n.multiply(mTarget)) >= (mStrict ? 1 : 0);
  }

  // At a minimum, exponents are nonincreasing: swapping an inversion
  // reduces n and increases sigma(n)/n. Raise a prefix one level.
  private void search(final int width, final int level, final Z n, final Z sigma) {
    Z x = n;
    Z s = sigma;
    Z upper = sigma;
    Z lower = n.multiply(mTarget);
    for (int k = 0; k < width; ++k) {
      final long p = mPrimes.get(k);
      x = x.multiply(p);
      if (x.compareTo(mBest) >= 0) {
        return;
      }
      final Z power = Z.valueOf(p).pow(level + 1);
      final Z sum = power.subtract(1).divide(p - 1);
      s = s.divide(sum).multiply(sum.add(power));
      if (enough(x, s)) {
        mBest = x;
        return;
      }
      // Even infinite exponents on this prefix improve the original
      // ratio only by the product of p^(level+1)/(p^(level+1)-1).
      upper = upper.multiply(power);
      lower = lower.multiply(power.subtract(1));
      if (upper.compareTo(lower) > 0) {
        search(k + 1, level + 1, x, s);
      }
    }
  }

  private Z solve(final long skip, final long denominator) {
    // Scale sigma throughout so comparisons remain integral.
    final Z scale = Z.valueOf(denominator);
    if (enough(Z.ONE, scale)) {
      return Z.ONE;
    }
    final Fast prime = new Fast();
    long p = 1;
    for (long j = 0; j < skip; ++j) {
      p = prime.nextPrime(p);
    }
    // Start with a feasible product of the largest prime powers <= p.
    Z product = Z.ONE;
    Z sigma = scale;
    do {
      p = prime.nextPrime(p);
      mPrimes.add(p);
      product = Z.ONE;
      sigma = scale;
      for (final long q : mPrimes) {
        long power = q;
        while (power <= p / q) {
          power *= q;
        }
        product = product.multiply(power);
        sigma = sigma.multiply(Z.valueOf(power).multiply(q).subtract(1).divide(q - 1));
      }
    } while (!enough(product, sigma));
    mBest = product;

    product = Z.ONE;
    sigma = scale;
    Z phi = Z.ONE;
    for (int k = 0; ; ++k) {
      if (k == mPrimes.size()) {
        p = prime.nextPrime(p);
        mPrimes.add(p);
      }
      final long q = mPrimes.get(k);
      product = product.multiply(q);
      if (product.compareTo(mBest) >= 0) {
        return mBest;
      }
      sigma = sigma.multiply(q + 1);
      if (enough(product, sigma)) {
        return product;
      }
      phi = phi.multiply(q - 1);
      if (product.multiply(scale).compareTo(phi.multiply(mTarget)) > 0) {
        search(k + 1, 1, product, sigma);
      }
    }
  }

  /**
   * Find the least qualifying integer.
   * @param skip number of excluded initial primes
   * @param target lower bound on the ratio of divisor sum to integer
   * @param strict whether equality is excluded
   * @return least qualifying integer
   */
  public static Z least(final long skip, final long target, final boolean strict) {
    return least(skip, target, 1, strict);
  }

  /**
   * Find the least qualifying integer for a rational abundancy threshold.
   * @param skip number of excluded initial primes
   * @param numerator numerator of the threshold
   * @param denominator positive denominator of the threshold
   * @param strict whether equality is excluded
   * @return least qualifying integer
   */
  public static Z least(final long skip, final long numerator, final long denominator, final boolean strict) {
    if (denominator <= 0) {
      throw new IllegalArgumentException();
    }
    return new RoughAbundancy(numerator, strict).solve(skip, denominator);
  }
}
