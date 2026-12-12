package irvine.math.group;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Minimum moduli for a product of two equal even cyclic subgroups of a unit group.
 * @author Gregory Morse
 */
public final class MinimumUnitGroupModulus {

  private static final class Choice {
    private final Z mPrime;
    private final Z mCost;
    private final int[] mCoverage;

    private Choice(final Z prime, final Z cost, final int[] coverage) {
      mPrime = prime;
      mCost = cost;
      mCoverage = coverage;
    }
  }

  private final Fast mPrime = new Fast();
  private final List<Choice> mChoices = new ArrayList<>();
  private final Set<Z> mUsed = new HashSet<>();
  private final Z[] mPrimes;
  private final Z[] mThresholds;
  private Z mBest;

  private MinimumUnitGroupModulus(final Z order) {
    final FactorSequence fs = Jaguar.factor(order);
    mPrimes = fs.toZArray();
    mThresholds = new Z[mPrimes.length];
    for (int k = 0; k < mPrimes.length; ++k) {
      mThresholds[k] = mPrimes[k].pow(fs.getExponent(mPrimes[k]));
    }
    Z q = nextPrime(order, Z.ONE);
    mBest = q.multiply(nextPrime(order, q));

    final Map<Z, TreeMap<Z, Choice>> profiles = new HashMap<>();
    final Z end = Z.ONE.shiftLeft(mPrimes.length);
    final boolean oddPrimeAlwaysSuppliesTwo = Z.TWO.equals(mThresholds[0]);
    for (Z mask = Z.ONE; mask.compareTo(end) < 0; mask = mask.add(1)) {
      if (oddPrimeAlwaysSuppliesTwo && !mask.testBit(0)) {
        continue;
      }
      Z step = Z.TWO;
      for (int j = 0; j < mThresholds.length; ++j) {
        if (mask.testBit(j)) {
          step = step.lcm(mThresholds[j]);
        }
      }
      final Z bound = mBest.divide2();
      int found = 0;
      for (q = step.add(1); q.compareTo(bound) < 0 && found < 2 * mPrimes.length; q = q.add(step)) {
        if (mPrime.isPrime(q)) {
          final int[] coverage = coverage(q);
          if (mask.equals(profile(coverage))) {
            add(profiles, q, q, coverage);
            ++found;
          }
        }
      }
    }
    for (int j = 1; j < mPrimes.length; ++j) {
      final Z p = mPrimes[j];
      final int[] coverage = coverage(p);
      coverage[j] = 1;
      add(profiles, p, p.multiply(mThresholds[j]), coverage);
    }
    final int[] twoCoverage = new int[mPrimes.length];
    twoCoverage[0] = 1;
    if (Z.TWO.equals(mThresholds[0])) {
      add(profiles, Z.TWO, Z.FOUR, twoCoverage.clone());
      twoCoverage[0] = 2;
      add(profiles, Z.TWO, Z.EIGHT, twoCoverage);
    } else {
      add(profiles, Z.TWO, mThresholds[0].shiftLeft(2), twoCoverage);
    }
    for (final TreeMap<Z, Choice> profile : profiles.values()) {
      mChoices.addAll(profile.values());
    }
    final int[] needed = new int[mPrimes.length];
    Arrays.fill(needed, 2);
    search(Z.ONE, needed);
  }

  private Z nextPrime(final Z step, final Z start) {
    Z k = start;
    do {
      k = k.add(step);
    } while (!mPrime.isPrime(k));
    return k;
  }

  private int[] coverage(final Z prime) {
    final Z order = prime.subtract(1);
    final int[] coverage = new int[mThresholds.length];
    for (int j = 0; j < coverage.length; ++j) {
      coverage[j] = order.mod(mThresholds[j]).isZero() ? 1 : 0;
    }
    return coverage;
  }

  private Z profile(final int[] coverage) {
    Z profile = Z.ZERO;
    for (int k = 0; k < coverage.length; ++k) {
      if (coverage[k] != 0) {
        profile = profile.setBit(k);
        if (coverage[k] == 2) {
          profile = profile.setBit(k + coverage.length);
        }
      }
    }
    return profile;
  }

  private void add(final Map<Z, TreeMap<Z, Choice>> profiles,
                   final Z p, final Z cost, final int[] coverage) {
    if (cost.compareTo(mBest) > 0) {
      return;
    }
    final TreeMap<Z, Choice> choices = profiles.computeIfAbsent(profile(coverage), k -> new TreeMap<>());
    choices.put(cost, new Choice(p, cost, coverage));
    // More than twice the number of demands is never needed. Beyond that,
    // a cheaper prime base having the same profile must be unused.
    if (choices.size() > 2 * coverage.length) {
      choices.pollLastEntry();
    }
  }

  private void search(final Z product, final int[] needed) {
    List<Choice> bestChoices = null;
    for (int k = 0; k < needed.length; ++k) {
      if (needed[k] > 0) {
        final List<Choice> choices = new ArrayList<>();
        for (final Choice c : mChoices) {
          if (c.mCoverage[k] > 0 && !mUsed.contains(c.mPrime) && product.multiply(c.mCost).compareTo(mBest) < 0) {
            choices.add(c);
          }
        }
        if (choices.isEmpty()) {
          return;
        }
        if (bestChoices == null || choices.size() < bestChoices.size()) {
          bestChoices = choices;
        }
      }
    }
    if (bestChoices == null) {
      mBest = mBest.min(product);
      return;
    }
    for (final Choice c : bestChoices) {
      final Z next = product.multiply(c.mCost);
      if (next.compareTo(mBest) < 0) {
        final int[] remaining = needed.clone();
        for (int k = 0; k < remaining.length; ++k) {
          remaining[k] = Math.max(0, remaining[k] - c.mCoverage[k]);
        }
        mUsed.add(c.mPrime);
        search(next, remaining);
        mUsed.remove(c.mPrime);
      }
    }
  }

  /**
   * Smallest modulus whose unit group contains two independent cyclic factors
   * of the specified even order.
   * @param order positive even order
   * @return minimum modulus
   */
  public static Z doubleSubgroup(final Z order) {
    return Z.TWO.equals(order) ? Z.EIGHT : new MinimumUnitGroupModulus(order).mBest;
  }
}
