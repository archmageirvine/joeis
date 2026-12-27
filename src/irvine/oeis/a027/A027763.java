package irvine.oeis.a027;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import irvine.factor.prime.Fast;
import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A027763 Smallest k such that 2^^n is not congruent to 2^^(n-1) mod k, where 2^^n denotes the power tower 2^2^...^2 (in which 2 appears n times).
 * @author Gregory Morse
 */
public class A027763 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final int mBase;
  private int mN = 0;
  private long mLimit = 4;

  protected A027763(final int base) {
    mBase = base;
  }

  /** Construct the sequence. */
  public A027763() {
    this(2);
  }

  // First p-power not dividing D(n) = T(n) - T(n-1) when p divides the base.
  // Its exponent is 1 + v_p(base) * T(n-2) for n >= 2.
  private long ramified(final long p, final int n, final long limit) {
    long q = p;
    if (n > 1) {
      int t = 1;
      for (int k = 2; k < n && t < 63; ++k) {
        int u = 1;
        for (int i = 0; i < t && u < 63; ++i) {
          u *= mBase;
        }
        t = u;
      }
      for (long b = mBase; b % p == 0; b /= p) {
        for (int i = 0; i < t; ++i) {
          if (q > limit / p) {
            return 0;
          }
          q *= p;
        }
      }
    }
    return q;
  }

  private void addTwo(final Map<Long, Long> res, final int n, final long limit) {
    // For odd bases v_2(D(n)) increases by v_2(base^2-1)-1 at each step.
    final long bits = Long.numberOfTrailingZeros(mBase - 1L) + (n - 1L) * (Long.numberOfTrailingZeros((long) mBase * mBase - 1) - 1);
    final long two = (mBase & 1) == 0 ? ramified(2, n, limit) : bits < 62 ? 2L << bits : 0;
    if (two != 0 && two <= limit) {
      res.put(2L, two);
    }
  }

  // Only the least missing power of each prime is needed (Chinese remainder theorem).
  private Map<Long, Long> powers(final int n, final long limit) {
    final Map<Long, Long> res = new HashMap<>();
    if (n == 1) {
      for (long p = 2; p <= limit; p = mPrime.nextPrime(p)) {
        long q = p;
        while ((mBase - 1) % q == 0) {
          q *= p;
        }
        if (q <= limit) {
          res.put(p, q);
        }
      }
      return res;
    }

    addTwo(res, n, limit);
    final Map<Long, Long> prev = powers(n - 1, limit / 2);
    // p-1 can be a power of two greater than limit/2.
    addTwo(prev, n - 1, limit);
    for (final Map.Entry<Long, Long> e : prev.entrySet()) {
      final long p = e.getKey();
      final long q = e.getValue();
      // A new odd prime s can fail only if ord_s(base) does not divide
      // D(n-1). Test its p-part by removing all but q/p from s-1.
      final long step = p == 2 ? q : 2 * q;
      for (long s = step + 1; s <= limit; s += step) {
        if (mBase % s != 0 && mPrime.isPrime(s)) {
          long k = (s - 1) / q;
          while (k % p == 0) {
            k /= p;
          }
          if (LongUtils.modPow(mBase, k * (q / p), s) != 1) {
            res.put(s, s);
          }
        }
      }
    }

    // If p divides D(n), lift by v_p(base^(p-1)-1), by LTE.
    for (final Map.Entry<Long, Long> e : prev.entrySet()) {
      final long p = e.getKey();
      final long q = e.getValue();
      if (p > 2 && !res.containsKey(p) && q <= limit / p) {
        if (mBase % p == 0) {
          final long v = ramified(p, n, limit);
          if (v != 0) {
            res.put(p, v);
          }
        } else {
          long v = q;
          while (v <= limit / p) {
            v *= p;
            if (LongUtils.modPow(mBase, p - 1, v / (q / p)) != 1) {
              res.put(p, v);
              break;
            }
          }
        }
      }
    }
    return res;
  }

  @Override
  public Z next() {
    ++mN;
    while (true) {
      final Map<Long, Long> m = powers(mN, mLimit);
      if (!m.isEmpty()) {
        return Z.valueOf(Collections.min(m.values()));
      }
      mLimit = Math.multiplyExact(mLimit, 2);
    }
  }
}
