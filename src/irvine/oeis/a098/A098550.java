package irvine.oeis.a098;

import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A098550 The Yellowstone permutation: a(n) = n if n &lt;= 3, otherwise the smallest number not occurring earlier having at least one common factor with a(n-2), but none with a(n-1).
 * @author Gregory Morse
 */
public class A098550 extends Sequence1 {

  /** Rules for which preceding terms must share a factor. */
  protected enum Rule {
    /** Share a factor with the penultimate term. */
    PENULTIMATE,
    /** Share a factor with the last term and retain an unused prime factor for the next step. */
    PREVIOUS,
    /** Share a factor with the sum of the two preceding terms. */
    SUM
  }

  private static final int LIMIT = 1 << 26;
  private static final int[] SMALL_PRIMES = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31};
  private final Set<Z> mUsed = new HashSet<>();
  private final BitSet mUsedSmall = new BitSet();
  private final BitSet[] mUsedMultiples = new BitSet[32];
  private final Map<Z, Z> mFirst = new HashMap<>();
  private final Rule mRule;
  private final boolean mSquareFree;
  private int mSquareFreeLimit = 1;
  private final long[] mSeed;
  private int mNextSeed;
  private Z mPrevious;
  private Z mPenultimate;

  /** Construct the sequence. */
  public A098550() {
    this(Rule.PENULTIMATE, 1, 2, 3);
  }

  /**
   * Construct a related greedy sequence.
   * @param rule divisibility rule
   * @param seed initial conditions
   */
  protected A098550(final Rule rule, final long... seed) {
    this(rule, false, seed);
  }

  /**
   * Construct a related greedy sequence restricted to squarefree terms.
   * @param rule divisibility rule
   * @param squareFree whether to reject candidates that are not squarefree
   * @param seed initial conditions
   */
  protected A098550(final Rule rule, final boolean squareFree, final long... seed) {
    mRule = rule;
    mSquareFree = squareFree;
    mSeed = seed.clone();
    for (final int p : SMALL_PRIMES) {
      mUsedMultiples[p] = new BitSet();
    }
    if (mSquareFree) {
      growSquareFreeLimit(1 << 14);
    }
  }

  private void excludeSmall(final int n) {
    mUsedSmall.set(n);
    for (final int p : SMALL_PRIMES) {
      if (n % p == 0) {
        mUsedMultiples[p].set(n / p);
      }
    }
  }

  private void growSquareFreeLimit(final int n) {
    final int old = mSquareFreeLimit;
    mSquareFreeLimit = Integer.highestOneBit(n) << 1;
    for (int p = 2; p * p < mSquareFreeLimit; ++p) {
      final int square = p * p;
      for (int k = ((old + square - 1) / square) * square; k < mSquareFreeLimit; k += square) {
        if (!mUsedSmall.get(k)) {
          excludeSmall(k);
        }
      }
    }
  }

  private boolean used(final Z n) {
    return n.bitLength() <= 26 ? mUsedSmall.get(n.intValue()) : mUsed.contains(n);
  }

  private Z firstUnused(final Z p) {
    Z first = mFirst.getOrDefault(p, p);
    while (used(first)) {
      first = first.add(p);
    }
    mFirst.put(p, first);
    return first;
  }

  private static boolean newPrimeFactor(final long term, final long previous) {
    long remaining = term;
    while (remaining != 1) {
      final long divisor = Functions.GCD.l(remaining, previous);
      if (divisor == 1) {
        return true;
      }
      remaining /= divisor;
    }
    return false;
  }

  private Z candidate(final Z p, final Z avoided, final Z bound) {
    Z first = firstUnused(p);
    if (first.bitLength() <= 26 && avoided.bitLength() < Long.SIZE && mPrevious.bitLength() < Long.SIZE) {
      final int prime = p.intValueExact();
      final long avoid = avoided.longValueExact();
      final long previous = mPrevious.longValueExact();
      final long end = bound != null && bound.bitLength() <= 26 ? bound.longValueExact() : LIMIT;
      final BitSet multiples = prime < mUsedMultiples.length ? mUsedMultiples[prime] : null;
      long k = first.longValueExact();
      while (k < end) {
        if (multiples != null) {
          // Skip whole blocks of previously used multiples of this prime.
          k = (long) prime * multiples.nextClearBit((int) (k / prime));
          if (k >= end) {
            break;
          }
        }
        if (mSquareFree && k >= mSquareFreeLimit) {
          growSquareFreeLimit((int) k);
          continue;
        }
        if ((multiples != null || !mUsedSmall.get((int) k)) && Functions.GCD.l(k, avoid) == 1
          && (mRule != Rule.PREVIOUS || newPrimeFactor(k, previous))) {
          return Z.valueOf(k);
        }
        k += prime;
      }
      first = Z.valueOf(k);
    }
    for (Z k = first; bound == null || k.compareTo(bound) < 0; k = k.add(p)) {
      if (!used(k) && k.gcd(avoided).equals(Z.ONE)
        && (mRule != Rule.PREVIOUS || newPrimeFactor(k, mPrevious))
        && (!mSquareFree || Predicates.SQUARE_FREE.is(k))) {
        return k;
      }
    }
    return null;
  }

  private static boolean newPrimeFactor(final Z term, final Z previous) {
    Z remaining = term;
    while (!remaining.equals(Z.ONE)) {
      final Z divisor = remaining.gcd(previous);
      if (divisor.equals(Z.ONE)) {
        return true;
      }
      remaining = remaining.divide(divisor);
    }
    return false;
  }

  private Z choose() {
    final Z shared = mRule == Rule.PREVIOUS ? mPrevious
      : mRule == Rule.SUM ? mPrevious.add(mPenultimate) : mPenultimate;
    final Z avoided = mRule == Rule.PREVIOUS ? mPenultimate : mPrevious;
    Z best = null;
    for (final Z p : Jaguar.factor(shared).toZArray()) {
      if (avoided.mod(p).isZero()) {
        continue;
      }
      // Only already used multiples can be skipped permanently: the
      // coprimality test changes with each output term.
      final Z candidate = candidate(p, avoided, best);
      if (candidate != null) {
        best = candidate;
      }
    }
    return best;
  }

  @Override
  public Z next() {
    final Z k = mNextSeed < mSeed.length ? Z.valueOf(mSeed[mNextSeed++]) : choose();
    if (k.bitLength() <= 26) {
      excludeSmall(k.intValueExact());
    } else {
      mUsed.add(k);
    }
    mPenultimate = mPrevious;
    mPrevious = k;
    return k;
  }
}
