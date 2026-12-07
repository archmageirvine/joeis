package irvine.factor.util;

import java.util.function.Consumer;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;

/**
 * Enumerate composite integers with a specified arithmetic derivative.
 * @author Gregory Morse
 */
public final class ArithmeticDerivativePreimage {

  private static final long LONG_LIMIT = Long.MAX_VALUE / 128;
  private final Fast mPrime = new Fast();
  private final Consumer<Z> mOutput;
  private final Z mLower;

  private ArithmeticDerivativePreimage(final Z lower, final Consumer<Z> output) {
    mLower = lower;
    mOutput = output;
  }

  /**
   * Find the preimages of a derivative greater than 1 in an interval.
   * @param target arithmetic derivative
   * @param lower exclusive lower bound
   * @param upper inclusive upper bound
   * @param output receives each preimage once, not necessarily in order
   */
  public static void search(final Z target, final Z lower, final Z upper, final Consumer<Z> output) {
    if (target.compareTo(Z.ONE) <= 0 || lower.signum() < 0) {
      throw new IllegalArgumentException();
    }
    // If n = uv with u,v > 1, then D(n) >= u+v >= 2 sqrt(n).
    final Z limit = upper.min(target.square().shiftRight(2));
    if (limit.compareTo(lower) > 0) {
      final ArithmeticDerivativePreimage search = new ArithmeticDerivativePreimage(lower, output);
      if (limit.compareTo(Z.valueOf(LONG_LIMIT)) <= 0 && target.bitLength() <= 63) {
        search.searchLong(1, 2, limit.longValueExact(), 1, 0, target.longValueExact(), lower.longValueExact());
      } else {
        search.searchBig(Z.ONE, Z.TWO, limit, Z.ONE, Z.ZERO, target);
      }
    }
  }

  // After taking the lower primes, solve a*D(u) + b*u = target.
  // If u is prime it is determined. Otherwise choose its least prime p.
  // Taking p^e divides the target by p^(e-1), changes a to a*p, and
  // changes b to a*e+b*p. The remaining factors are strictly larger.
  private void searchLong(final long prefix, final long least, final long limit, final long a, final long b,
                          final long target, final long lower) {
    final long cap = b == 0 ? limit : Math.min(limit, target / b);
    if (prefix * cap <= lower || cap == 0) {
      return;
    }
    if (b == target && prefix > lower) {
      mOutput.accept(Z.valueOf(prefix));
    }
    if (b > 0 && target > a && (target - a) % b == 0) {
      final long p = (target - a) / b;
      if (p >= least && p <= cap && prefix * p > lower && mPrime.isPrime(p)) {
        mOutput.accept(Z.valueOf(prefix * p));
      }
    }
    if (least > cap / least) {
      return;
    }
    // With at most floor(log2(cap)) factors, D(u)/u <= floor(log2(cap))/p.
    final long excess = target - b * cap;
    final long primeCap = excess > 0 ? a * cap * (Long.SIZE - 1 - Long.numberOfLeadingZeros(cap)) / excess : cap;
    for (long p = mPrime.nextPrime(least - 1); p <= primeCap && p <= cap / p; p = mPrime.nextPrime(p)) {
      if (2 * a * p + b * p * p > target) {
        break;
      }
      long power = p;
      long t = target;
      long newB = a + b * p;
      final long newA = a * p;
      while (newB <= t) {
        searchLong(prefix * power, p + 1, cap / power, newA, newB, t, lower);
        if (power > cap / p || t % p != 0) {
          break;
        }
        power *= p;
        t /= p;
        newB += a;
      }
    }
  }

  private void searchBig(final Z prefix, final Z least, final Z limit, final Z a, final Z b, final Z target) {
    final Z cap = b.isZero() ? limit : limit.min(target.divide(b));
    if (prefix.multiply(cap).compareTo(mLower) <= 0 || cap.isZero()) {
      return;
    }
    if (b.equals(target) && prefix.compareTo(mLower) > 0) {
      mOutput.accept(prefix);
    }
    if (!b.isZero() && target.compareTo(a) > 0) {
      final Z[] qr = target.subtract(a).divideAndRemainder(b);
      final Z p = qr[0];
      if (qr[1].isZero() && p.compareTo(least) >= 0 && p.compareTo(cap) <= 0
          && prefix.multiply(p).compareTo(mLower) > 0 && mPrime.isPrime(p)) {
        mOutput.accept(prefix.multiply(p));
      }
    }
    if (least.square().compareTo(cap) > 0) {
      return;
    }
    final Z excess = target.subtract(b.multiply(cap));
    final Z primeCap = excess.signum() > 0 ? a.multiply(cap).multiply(cap.bitLength() - 1).divide(excess) : cap;
    for (Z p = mPrime.nextPrime(least.subtract(1)); p.compareTo(primeCap) <= 0 && p.square().compareTo(cap) <= 0;
         p = mPrime.nextPrime(p)) {
      if (a.multiply(p).multiply2().add(b.multiply(p.square())).compareTo(target) > 0) {
        break;
      }
      Z power = p;
      Z t = target;
      Z newB = a.add(b.multiply(p));
      final Z newA = a.multiply(p);
      while (newB.compareTo(t) <= 0) {
        searchBig(prefix.multiply(power), p.add(1), cap.divide(power), newA, newB, t);
        if (power.multiply(p).compareTo(cap) > 0 || !t.mod(p).isZero()) {
          break;
        }
        power = power.multiply(p);
        t = t.divide(p);
        newB = newB.add(a);
      }
    }
  }
}
