package irvine.oeis.a097;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A097212 Numbers n such that A076078(n) &gt; A076078(m) for all m &lt; n, A076078(n) being the number of sets of distinct positive integers with a least common multiple of n.
 * @author Gregory Morse
 */
public class A097212 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final List<Long> mPrimes = new ArrayList<>();
  private final List<Z[]> mLimits = new ArrayList<>();
  private final TreeMap<Z, Z> mRecords = new TreeMap<>();
  private Z mLower = Z.ZERO;
  private Z mUpper = Z.ONE;
  private Z mPrimorial = Z.ONE;
  private long mNextPrime = 2;
  private Z mBest = Z.ZERO;
  private int mNeed;
  private int[] mExponents;

  private Z count(final int length) {
    if (length == 0) {
      return Z.ONE;
    }
    Map<Integer, Integer> boxes = new HashMap<>();
    boxes.put(1, 1);
    for (int k = 0; k < length; ++k) {
      final int e = mExponents[k];
      final Map<Integer, Integer> next = new HashMap<>();
      for (final Map.Entry<Integer, Integer> box : boxes.entrySet()) {
        final int size = box.getKey();
        final int coefficient = box.getValue();
        next.merge(Math.multiplyExact(size, e + 1), coefficient, Integer::sum);
        next.merge(Math.multiplyExact(size, e), -coefficient, Integer::sum);
      }
      next.values().removeIf(c -> c == 0);
      boxes = next;
    }
    Z total = Z.ZERO;
    for (final Map.Entry<Integer, Integer> box : boxes.entrySet()) {
      total = total.add(Z.valueOf(box.getValue()).shiftLeft(box.getKey()));
    }
    return total;
  }

  private void offer(final Z n, final long tau, final int length) {
    final Map.Entry<Z, Z> predecessor = mRecords.floorEntry(n);
    final Z best = predecessor == null ? mBest : predecessor.getValue();
    if (tau < best.bitLength()) {
      return;
    }
    final Z count = count(length);
    if (count.compareTo(best) > 0) {
      // Keep only records within the current interval. Inserting a record
      // earlier in the interval may disqualify some later candidates.
      Map.Entry<Z, Z> successor = mRecords.higherEntry(n);
      while (successor != null && successor.getValue().compareTo(count) <= 0) {
        mRecords.remove(successor.getKey());
        successor = mRecords.higherEntry(n);
      }
      mRecords.put(n, count);
    }
  }

  private void search(final int k, final Z n, final int maxExponent, final long tau) {
    if (tau >= mNeed && n.compareTo(mLower) > 0) {
      offer(n, tau, k);
    }
    if (k < mPrimes.size()) {
      final long p = mPrimes.get(k);
      final Z[] limits = mLimits.get(k);
      // Each additional prime factor costs at least p and can at most
      // double the number of divisors. Ignore prefixes that cannot
      // reach the number of divisors needed to set a record.
      final int doublings = tau >= mNeed ? 1
        : Integer.SIZE - Integer.numberOfLeadingZeros((int) ((mNeed - 1L) / tau));
      if (n.compareTo(limits[doublings - 1]) > 0) {
        return;
      }
      final Z limit = limits[0];
      Z value = n;
      for (int e = 1; e <= maxExponent && value.compareTo(limit) <= 0; ++e) {
        value = value.multiply(p);
        mExponents[k] = e;
        search(k + 1, value, e, Math.multiplyExact(tau, e + 1L));
      }
    }
  }

  @Override
  public Z next() {
    while (mRecords.isEmpty()) {
      // LCM subset counts depend only on prime exponents. The smallest
      // integer with a given signature uses consecutive primes starting
      // at 2 in decreasing exponent order, so only these can set records.
      while (mPrimorial.multiply(mNextPrime).compareTo(mUpper) <= 0) {
        mPrimes.add(mNextPrime);
        mPrimorial = mPrimorial.multiply(mNextPrime);
        mNextPrime = mPrime.nextPrime(mNextPrime);
      }
      mLimits.clear();
      mNeed = mBest.bitLength();
      final int length = Math.max(1, Integer.SIZE - Integer.numberOfLeadingZeros(mNeed - 1));
      for (final long p : mPrimes) {
        final Z[] limits = new Z[length];
        Z limit = mUpper;
        for (int k = 0; k < length; ++k) {
          limit = limit.divide(p);
          limits[k] = limit;
        }
        mLimits.add(limits);
      }
      mExponents = new int[mPrimes.size()];
      search(0, Z.ONE, mUpper.bitLength() - 1, 1);
      mLower = mUpper;
      // Short intervals keep the time before an individual record bounded
      // without changing which signatures are examined.
      mUpper = mUpper.add(mUpper.divide(4).max(Z.ONE));
    }
    final Map.Entry<Z, Z> record = mRecords.pollFirstEntry();
    mBest = record.getValue();
    return record.getKey();
  }
}
