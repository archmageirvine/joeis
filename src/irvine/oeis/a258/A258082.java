package irvine.oeis.a258;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A258082 Smallest magic constant of most-perfect magic squares of order 2n composed of distinct prime numbers.
 * @author Georg Fischer
 */
public class A258082 extends AbstractSequence {

  private final Fast mPrime = new Fast();
  private int mN = 1;
  private int[] mRows;
  private int[] mCols;
  private boolean[] mFree;
  private final Map<Integer, List<Integer>> mPartners = new HashMap<>();

  /** Construct the sequence. */
  public A258082() {
    super(2);
  }

  private static boolean balanced(final int[] a, final int k, final long sum) {
    return k == a.length ? sum == 0 : balanced(a, k + 1, sum + a[k]) || balanced(a, k + 1, sum - a[k]);
  }

  // Every row/column pair accounts for four primes. Reserve both
  // complementary pairs, undoing the reservations on backtracking.
  private boolean rows(final int k, final int limit) {
    if (k == mN) {
      return (mN & 1) == 0 || balanced(mRows, 1, mRows[0]);
    }
    for (final int r : mPartners.get(mCols[0])) {
      if (r >= limit) {
        break;
      }
      mRows[k] = r;
      int j = 0;
      while (j < mN && mFree[r + mCols[j]] && mFree[Math.abs(r - mCols[j])]) {
        mFree[r + mCols[j]] = false;
        mFree[Math.abs(r - mCols[j])] = false;
        ++j;
      }
      if (j == mN && rows(k + 1, r)) {
        return true;
      }
      while (--j >= 0) {
        mFree[r + mCols[j]] = true;
        mFree[Math.abs(r - mCols[j])] = true;
      }
    }
    return false;
  }

  private boolean columns(final List<Integer> candidates, final int k, final int start) {
    if (k == mN) {
      return ((mN & 1) == 0 || balanced(mCols, 1, mCols[0])) && rows(1, mRows[0]);
    }
    for (int j = start; j <= candidates.size() - (mN - k); ++j) {
      final int c = candidates.get(j);
      if (c >= mRows[0]) {
        break;
      }
      if (mPartners.get(c).size() >= mN) {
        mCols[k] = c;
        mFree[mRows[0] + c] = false;
        mFree[mRows[0] - c] = false;
        if (columns(candidates, k + 1, j + 1)) {
          return true;
        }
        mFree[mRows[0] + c] = true;
        mFree[mRows[0] - c] = true;
      }
    }
    return false;
  }

  // With complementary sum t, the 2 X 2 rule gives
  // (-1)^(i+j)*(2*a(i,j)-t) = r(i)+c(j). Center the two lists so that
  // shifting by n negates each. Thus r and c are integral, and distinct
  // primes require nonzero magnitudes and distinct |r +/- c| throughout.
  // For odd n each list must admit signs summing to zero (row and
  // column sums); for even n the alternating sums cancel automatically.
  private boolean exists(final int t) {
    mFree = new boolean[t];
    mPartners.clear();
    final List<Integer> differences = new ArrayList<>();
    for (int p = 3; p < t / 2; p += 2) {
      if (mPrime.isPrime(p) && mPrime.isPrime(t - p)) {
        differences.add(t - 2 * p);
        mFree[t - 2 * p] = true;
      }
    }
    if (differences.size() < 2 * mN * mN) {
      return false;
    }
    for (final int a : differences) {
      for (final int b : differences) {
        if (b < a) {
          final int x = (a + b) / 2;
          final int y = (a - b) / 2;
          mPartners.computeIfAbsent(x, key -> new ArrayList<>()).add(y);
          mPartners.computeIfAbsent(y, key -> new ArrayList<>()).add(x);
        }
      }
    }
    for (final List<Integer> list : mPartners.values()) {
      Collections.sort(list);
    }
    // Transpose if necessary to put the largest magnitude in the rows.
    for (final Map.Entry<Integer, List<Integer>> e : mPartners.entrySet()) {
      mRows[0] = e.getKey();
      if (columns(e.getValue(), 0, 0)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    mRows = new int[++mN];
    mCols = new int[mN];
    // An odd complementary sum would require a 2 in every pair.
    for (int t = 2; ; t = Math.addExact(t, 2)) {
      if (exists(t)) {
        return Z.valueOf(t).multiply(mN);
      }
    }
  }
}
