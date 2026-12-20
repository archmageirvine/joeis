package irvine.oeis.a126;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A126029 The smallest positive k such that ( sopfr(k)*tau(k) )^n = sigma(k) where sopfr is the sum of prime factors with multiplicity (A001414).
 * @author Georg Fischer
 */
public class A126029 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private int mN = 0;
  private long mBest;

  private static final class Power {
    private final long mPrime;
    private final long mValue;
    private final long mSigma;
    private final long mSum;
    private final int mCount;

    private Power(final long p, final long value, final long sigma, final int e) {
      mPrime = p;
      mValue = value;
      mSigma = sigma;
      mSum = e * p;
      mCount = e + 1;
    }
  }

  // If p^e exactly divides k, then e+1 divides r = sopfr(k)*tau(k)
  // and sigma(p^e) divides r^n. Compute the resulting step size for r.
  private long step(final Power power, final int upper) {
    final FactorSequence fs = Jaguar.factor(power.mSigma);
    Z divisor = Z.ONE;
    for (final Z q : fs.toZArray()) {
      divisor = divisor.multiply(q.pow((fs.getExponent(q) + mN - 1) / mN));
    }
    return divisor.lcm(power.mCount).lcm(2).min(Z.valueOf(upper + 1L)).longValueExact();
  }

  private void search(final List<Power> choices, final int end, final long last, final long sigma, final long k, final long sum, final long root) {
    for (int j = end - 1; j >= 0; --j) {
      final Power a = choices.get(j);
      if (a.mPrime != last && root % a.mCount == 0 && sigma % a.mSigma == 0) {
        final long next = k * a.mValue;
        final long s = sum + a.mSum;
        final long r = root / a.mCount;
        if (sigma == a.mSigma) {
          if (s == r && next < mBest) {
            mBest = next;
          }
        } else if (next < mBest && 2 * (s + 2) <= r) {
          search(choices, j, a.mPrime, sigma / a.mSigma, next, s, r);
        }
      }
    }
  }

  private boolean block(final int lower, final int upper) {
    final long limit = Z.valueOf(upper).pow(mN).min(Z.valueOf(Long.MAX_VALUE)).longValueExact();
    final List<List<Power>> buckets = new ArrayList<>();
    // The root is even: either tau(k) is even or k is a square.
    for (int r = lower; r < upper; r += 2) {
      buckets.add(new ArrayList<>());
    }
    for (long p = 2; 2 * p <= upper; p = mPrime.nextPrime(p)) {
      long value = 1;
      long sigma = 1;
      for (int e = 1; e * (e + 1L) * p <= upper && value <= (limit - sigma) / p; ++e) {
        value *= p;
        sigma += value;
        final Power a = new Power(p, value, sigma, e);
        final long step = step(a, upper);
        final long min = Math.max(lower + 1L, a.mCount * a.mSum);
        for (long r = (min + step - 1) / step * step; r <= upper; r += step) {
          buckets.get((int) (r - lower) / 2 - 1).add(a);
        }
      }
    }
    for (int r = lower + 2; r <= upper; r += 2) {
      final long sigma = Z.valueOf(r).pow(mN).longValueExact();
      // A signed long has at most 15 distinct prime factors. Even the
      // product of p/(p-1) for the first 15 primes is less than 8.
      if (sigma / 8 >= mBest) {
        return true;
      }
      final List<Power> choices = buckets.get((r - lower) / 2 - 1);
      search(choices, choices.size(), 0, sigma, 1, 0, r);
    }
    return false;
  }

  @Override
  public Z next() {
    ++mN;
    mBest = Long.MAX_VALUE;
    int lower = 0;
    for (int upper = 128; !block(lower, upper); upper = Math.multiplyExact(upper, 4)) {
      lower = upper;
    }
    return Z.valueOf(mBest);
  }
}
