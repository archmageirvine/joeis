package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Highly composite numbers by exact prime exchanges and a merge of largest-prime ranges.
 * @author Gregory Morse
 */
public class StreamingHighlyCompositeNumbers extends Sequence1 {

  private static final class Candidate {
    private final Z mValue;
    private final Z mDivisors;
    private final Z mLargestPrime;

    private Candidate(final Z value, final Z divisors, final Z largestPrime) {
      mValue = value;
      mDivisors = divisors;
      mLargestPrime = largestPrime;
    }
  }

  private final List<Z> mPrimes = new ArrayList<>(List.of(Z.TWO, Z.THREE));
  private final NavigableMap<Z, Candidate> mPending = new TreeMap<>();
  private final Map<Z, Map<Integer, Integer>> mLowerBounds = new HashMap<>();
  private final Map<Z, Map<Long, Integer>> mUpperBounds = new HashMap<>();
  private Z mUnopened = Z.TWO;
  private Z mRecord = Z.ZERO;
  private Z mLargestPrime = Z.ONE;

  /** Construct the sequence. */
  public StreamingHighlyCompositeNumbers() {
    offer(Z.ONE, Z.ONE, Z.ONE);
  }

  private void offer(final Z value, final Z divisors, final Z largestPrime) {
    if (divisors.compareTo(mRecord) <= 0) {
      return;
    }
    // Keep only records among all ranges opened so far. A later unseen
    // range can eliminate an entry, but cannot undo this dominance.
    final Map.Entry<Z, Candidate> before = mPending.floorEntry(value);
    if (before != null && before.getValue().mDivisors.compareTo(divisors) >= 0) {
      return;
    }
    Map.Entry<Z, Candidate> after = mPending.higherEntry(value);
    while (after != null && after.getValue().mDivisors.compareTo(divisors) <= 0) {
      mPending.remove(after.getKey());
      after = mPending.higherEntry(value);
    }
    mPending.put(value, new Candidate(value, divisors, largestPrime));
  }

  private static int log(final Z base, final Z value) {
    int e = 0;
    for (Z q = base; q.compareTo(value) <= 0; q = q.multiply(base)) {
      ++e;
    }
    return e;
  }

  private static int lower(final int a, final Z q) {
    int lo = 0;
    // Replace 2^u by q^v < 2^u. If the divisor count does not drop,
    // the original number cannot be a record.
    for (int u = 1; u <= a; ++u) {
      final int v = log(q, Z.ONE.shiftLeft(u).subtract(1));
      lo = Math.max(lo, Math.toIntExact((a - u + 1L) * v / u));
    }
    return lo;
  }

  private static int upper(final int a, final Z q, final int cap) {
    int hi = cap;
    Z power = Z.ONE;
    // The reverse exchange gives an upper bound on the exponent of q.
    for (int v = 1; v <= cap; ++v) {
      power = power.multiply(q);
      final int u = power.subtract(1).bitLength() - 1;
      if (u > 0) {
        hi = Math.min(hi, Math.toIntExact(v - 2L + (v * (a + 1L) + u - 1) / u));
      }
    }
    return hi;
  }

  private static final class Range {
    private final Z[][] mPowers;
    private final int mSize;
    private final int[] mLo;
    private final int[] mHi;
    private final Z[] mTail;
    private final Z[] mThrees;
    private final Map<Z, Z> mCandidates;
    private final Z mEarlierRecord;
    private final Z[][] mThresholds;
    private int mNeedTwo = 0;
    private int mAllowTwo = 0;
    private int mNeedThree = 0;

    private Range(final Z[][] powers, final int[] lo, final int[] hi, final Z[] tail, final Z[] threes,
                  final Map<Z, Z> candidates, final Z earlierRecord) {
      mPowers = powers;
      mSize = lo.length;
      mLo = lo;
      mHi = hi;
      mTail = tail;
      mThrees = threes;
      mCandidates = candidates;
      mEarlierRecord = earlierRecord;
      mThresholds = new Z[hi[0] + 1][mSize];
      for (int i = 0; i < mSize; ++i) {
        mNeedTwo += lo[i] >= 2 ? 1 : 0;
        mAllowTwo += hi[i] >= 2 ? 1 : 0;
        mNeedThree += lo[i] >= 3 ? 1 : 0;
      }
      for (int cap = 1; cap <= hi[0]; ++cap) {
        Z maximum = Z.ONE;
        for (int i = mSize - 1; i >= 0; --i) {
          maximum = maximum.multiply(1L + Math.min(cap, hi[i]));
          mThresholds[cap][i] = earlierRecord.divide(maximum);
        }
      }
    }

    private void tail(final int i, final int cap, final Z value, final Z tau) {
      final int first = Math.max(i, mNeedTwo);
      final int end = cap == 2 ? Math.max(i, mAllowTwo) : i;
      if (first <= end) {
        // The entire suffix is a run of twos followed by a run of ones.
        // mTail[i] is the product of the suffix primes.
        Z n = value.multiply(mTail[i]).multiply(mTail[i].divide(mTail[first]));
        Z part = tau.multiply(mThrees[first - i]);
        for (int j = first; j <= end; ++j) {
          final Z count = part.shiftLeft(mSize - j);
          if (count.compareTo(mEarlierRecord) > 0) {
            mCandidates.merge(count, n, Z::min);
          }
          if (j < end) {
            n = n.multiply(mPowers[j][1]);
            part = part.multiply(3);
          }
        }
      }
    }

    private void visit(final int i, final int cap, final Z value, final Z tau) {
      if (i == mSize) {
        if (tau.compareTo(mEarlierRecord) > 0) {
          mCandidates.merge(tau, value, Z::min);
        }
        return;
      }
      final int upper = Math.min(cap, mHi[i]);
      // All products in this range are later than the last emitted record.
      // Even the largest allowed suffix exponents cannot rescue this prefix.
      if (upper < mLo[i] || tau.compareTo(mThresholds[upper][i]) <= 0) {
        return;
      }
      if (upper <= 2 && i >= mNeedThree) {
        tail(i, upper, value, tau);
      } else {
        for (int e = mLo[i]; e <= upper; ++e) {
          visit(i + 1, e, value.multiply(mPowers[i][e]), tau.multiply(e + 1L));
        }
      }
    }
  }

  private void openRange() {
    final int size = mPrimes.size() - 1;
    final Z last = mPrimes.get(size - 1);
    final Z next = mPrimes.get(size);
    final int[] baseLo = new int[size];
    final int[] baseHi = new int[size];
    final Z[][] powers = new Z[size][];
    final Z[] tail = new Z[size + 1];
    final Z[] threes = new Z[size + 1];
    tail[size] = Z.ONE;
    threes[0] = Z.ONE;
    for (int i = 0; i < size; ++i) {
      // Replacing a largest prime by a power of q, or replacing a power
      // of q by the least absent prime, yields these integer bounds.
      final Z q = mPrimes.get(i);
      baseLo[i] = log(q, last);
      baseHi[i] = 2 * log(q, next);
      powers[i] = new Z[baseHi[i] + 1];
      powers[i][0] = Z.ONE;
      for (int e = 1; e < powers[i].length; ++e) {
        powers[i][e] = powers[i][e - 1].multiply(q);
      }
      threes[i + 1] = threes[i].multiply(3);
    }
    for (int i = size - 1; i >= 0; --i) {
      tail[i] = tail[i + 1].multiply(mPrimes.get(i));
    }

    final Map<Z, Z> candidates = new HashMap<>();
    for (int a = baseLo[0]; a <= baseHi[0]; ++a) {
      final int two = a;
      final int[] lo = baseLo.clone();
      final int[] hi = baseHi.clone();
      lo[0] = a;
      hi[0] = a;
      for (int i = 1; i < size; ++i) {
        final Z q = mPrimes.get(i);
        final int cap = hi[i];
        final int low = mLowerBounds.computeIfAbsent(q, z -> new HashMap<>()).computeIfAbsent(a, e -> lower(e, q));
        final long key = ((long) a << 32) | cap;
        final int high = mUpperBounds.computeIfAbsent(q, z -> new HashMap<>())
          .computeIfAbsent(key, k -> upper(two, q, cap));
        lo[i] = Math.max(low, lo[i]);
        hi[i] = Math.min(high, hi[i - 1]);
      }
      boolean possible = true;
      for (int i = size - 1; i > 0; --i) {
        lo[i - 1] = Math.max(lo[i - 1], lo[i]);
        possible &= lo[i] <= hi[i];
      }
      if (possible && lo[0] <= hi[0]) {
        new Range(powers, lo, hi, tail, threes, candidates, mRecord).visit(1, a, powers[0][a], Z.valueOf(a + 1L));
      }
    }
    final List<Map.Entry<Z, Z>> ordered = new ArrayList<>(candidates.entrySet());
    ordered.sort(Comparator.comparing(Map.Entry::getValue));
    Z best = Z.ZERO;
    for (final Map.Entry<Z, Z> e : ordered) {
      if (e.getKey().compareTo(best) > 0) {
        best = e.getKey();
        offer(e.getValue(), best, last);
      }
    }
    Z unopened = Z.ONE;
    for (final Z q : mPrimes) {
      unopened = unopened.multiply(q.pow(log(q, next)));
    }
    mUnopened = unopened;
    mPrimes.add(Functions.PRIME.z(size + 2));
  }

  @Override
  public Z next() {
    while (true) {
      // The product of minimum prime powers bounds this and every later
      // unopened range. No candidate below it can be missed.
      while (mPending.isEmpty() || mPending.firstKey().compareTo(mUnopened) >= 0) {
        openRange();
      }
      final Candidate n = mPending.pollFirstEntry().getValue();
      if (n.mDivisors.compareTo(mRecord) > 0) {
        mRecord = n.mDivisors;
        mLargestPrime = n.mLargestPrime;
        return n.mValue;
      }
    }
  }

  /**
   * Get the largest prime factor of the most recently emitted record.
   * @return largest prime factor, or one for the record one
   */
  protected Z largestPrime() {
    return mLargestPrime;
  }
}
