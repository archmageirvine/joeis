package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A403562 Least positive integer k such that sigma(k) &gt;= n*k, sigma(k) is divisible by n, and the divisors of k cannot be partitioned into n sets of equal sum.
 * @author Gregory Morse
 */
public class A403562 extends AbstractSequence {

  private final Fast mPrime = new Fast();
  private final List<Z> mPrimes = new ArrayList<>();
  private int mGroups = 1;
  private Z mBest;

  /** Construct the sequence. */
  public A403562() {
    super(2);
    mPrimes.add(Z.TWO);
  }

  private Z prime(final int i) {
    while (mPrimes.size() <= i) {
      final Z p = mPrimes.get(mPrimes.size() - 1);
      mPrimes.add(p.bitLength() < Long.SIZE - 1 ? Z.valueOf(mPrime.nextPrime(p.longValueExact())) : mPrime.nextPrime(p));
    }
    return mPrimes.get(i);
  }

  private boolean potential(Z n, Z sigma, final Z p) {
    Z required = n.multiply(mGroups);
    final Z predecessor = p.subtract(1);
    // Future primes are at least p, each contributing at most p/(p-1).
    // Buying each hypothetical prime at the minimum cost p is optimistic.
    while (sigma.compareTo(required) < 0) {
      n = n.multiply(p);
      if (n.compareTo(mBest) >= 0) {
        return false;
      }
      sigma = sigma.multiply(p);
      required = required.multiply(predecessor);
    }
    return true;
  }

  private static boolean greedy(final Z[] weights, final Z[] caps, final boolean tight) {
    final Z[] left = caps.clone();
    Arrays.sort(left);
    for (int i = weights.length - 1; i >= 0; --i) {
      int bin = left.length - 1;
      if (tight) {
        bin = 0;
        while (bin < left.length && left[bin].compareTo(weights[i]) < 0) {
          ++bin;
        }
      }
      if (bin == left.length || left[bin].compareTo(weights[i]) < 0) {
        return false;
      }
      left[bin] = left[bin].subtract(weights[i]);
      Arrays.sort(left);
    }
    return true;
  }

  private static boolean pack(final Z[] weights, final int i, final Z[] caps, final Z[] gcd, final Set<List<Z>> failed) {
    if (caps[caps.length - 2].isZero()) {
      return true;
    }
    if (weights[i].compareTo(caps[caps.length - 1]) > 0) {
      return false;
    }
    if (!gcd[i].isOne()) {
      for (final Z cap : caps) {
        if (!cap.mod(gcd[i]).isZero()) {
          return false;
        }
      }
    }
    // The total remaining capacity determines i, since every weight is positive.
    final List<Z> key = List.of(caps);
    if (failed.contains(key)) {
      return false;
    }
    for (int j = caps.length - 1; j >= 0 && caps[j].compareTo(weights[i]) >= 0; --j) {
      if (j == caps.length - 1 || !caps[j].equals(caps[j + 1])) {
        final Z[] next = caps.clone();
        next[j] = next[j].subtract(weights[i]);
        Arrays.sort(next);
        if (pack(weights, i - 1, next, gcd, failed)) {
          return true;
        }
        // A solution can exchange this bin's smaller items for the exact fit.
        if (caps[j].equals(weights[i])) {
          break;
        }
      }
    }
    if (failed.size() < 60000) {
      failed.add(key);
    }
    return false;
  }

  private static boolean pack(final Z[] weights, final Z[] caps) {
    if (greedy(weights, caps, false) || greedy(weights, caps, true)) {
      return true;
    }
    final Z[] gcd = new Z[weights.length];
    gcd[0] = weights[0];
    for (int i = 1; i < gcd.length; ++i) {
      gcd[i] = gcd[i - 1].gcd(weights[i]);
    }
    final Z[] sorted = caps.clone();
    Arrays.sort(sorted);
    return pack(weights, weights.length - 1, sorted, gcd, new HashSet<>());
  }

  private boolean split(final Z[] core, final Z p, final Z target,
                        final Z[] unscaled, final int i, final Z total, final Z lo, final Z hi) {
    if (i == mGroups) {
      if (!total.isZero() || !pack(core, unscaled)) {
        return false;
      }
      final Z[] scaled = new Z[mGroups];
      for (int j = 0; j < mGroups; ++j) {
        scaled[j] = target.subtract(unscaled[j]).divide(p);
      }
      return pack(core, scaled);
    }
    final int remaining = mGroups - i - 1;
    final Z end = hi.min(total.divide(remaining + 1));
    final Z residue = target.mod(p);
    for (Z q = lo.max(total.subtract(hi.multiply(remaining))); q.compareTo(end) <= 0; q = q.add(1)) {
      unscaled[i] = residue.add(q.multiply(p));
      if (split(core, p, target, unscaled, i + 1, total.subtract(q), q, hi)) {
        return true;
      }
    }
    return false;
  }

  private static Z primePowerSum(final Z p, final int exponent) {
    return p.pow(exponent + 1).subtract(1).divide(p.subtract(1));
  }

  private boolean layered(final Z sigma, final FactorSequence fs) {
    final Z target = sigma.divide(mGroups);
    final Z[] primes = fs.toZArray();
    for (final Z p : primes) {
      final Z primeFreeSum = sigma.divide(primePowerSum(p, fs.getExponent(p)));
      if (target.mod(p).multiply(mGroups).compareTo(primeFreeSum) > 0) {
        return false;
      }
    }
    final Z[] weights = fs.divisorsSorted();
    final Z[] caps = new Z[mGroups];
    Arrays.fill(caps, target);
    if (greedy(weights, caps, false) || greedy(weights, caps, true)) {
      return true;
    }
    for (int i = primes.length - 1; i >= 0; --i) {
      final Z p = primes[i];
      if (fs.getExponent(p) != 1) {
        continue;
      }
      final Z primeFreeSum = sigma.divide(p.add(1));
      if (primeFreeSum.divide(p).compareTo(Z.valueOf(24)) <= 0) {
        // Divisors are a copy of the core and its p-scaled copy. The unscaled
        // contribution of each bin must be congruent to target modulo p.
        final Z[] core = Arrays.stream(weights).filter(d -> !d.mod(p).isZero()).toArray(Z[]::new);
        final Z residue = target.mod(p);
        return split(core, p, target, new Z[mGroups], 0,
          primeFreeSum.subtract(residue.multiply(mGroups)).divide(p), target.divide(p).subtract(primeFreeSum).max(Z.ZERO),
          target.divide(p).min(primeFreeSum.subtract(residue).divide(p)));
      }
    }
    return pack(weights, caps);
  }

  private void visit(final Z n, final Z sigma, final int index, final FactorSequence fs) {
    if (sigma.compareTo(n.multiply(mGroups)) >= 0 && sigma.mod(mGroups) == 0) {
      for (final Z p : fs.toZArray()) {
        final int exponent = fs.getExponent(p);
        final Z small = sigma.divide(primePowerSum(p, exponent));
        if (small.mod(mGroups) == 0 && small.compareTo(n.divide(p.pow(exponent)).multiply(mGroups)) >= 0) {
          // Any partition of the smaller unitary divisor lifts to this whole
          // branch; if it is already an exception, the branch cannot be minimal.
          return;
        }
      }
      if (!layered(sigma, fs)) {
        mBest = n;
      }
      return;
    }
    for (int j = index; ; ++j) {
      final Z p = prime(j);
      if (n.multiply(p).compareTo(mBest) >= 0 || !potential(n, sigma, p)) {
        return;
      }
      Z power = p;
      Z sum = Z.ONE.add(p);
      for (int e = 1; n.multiply(power).compareTo(mBest) < 0; ++e) {
        final FactorSequence next = new FactorSequence(fs);
        next.add(p, FactorSequence.PRIME, e);
        visit(n.multiply(power), sigma.multiply(sum), j + 1, next);
        power = power.multiply(p);
        sum = sum.add(power);
      }
    }
  }

  @Override
  public Z next() {
    ++mGroups;
    // The bound is only a search window. Increase it until a witness is found.
    Z limit = Z.ONE.shiftLeft(2L * mGroups * mGroups);
    while (true) {
      mBest = limit;
      visit(Z.ONE, Z.ONE, 0, new FactorSequence());
      if (mBest.compareTo(limit) < 0) {
        return mBest;
      }
      limit = limit.shiftLeft(4);
    }
  }
}
