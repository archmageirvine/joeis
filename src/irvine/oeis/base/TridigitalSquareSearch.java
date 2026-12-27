package irvine.oeis.base;

import java.util.TreeSet;

import irvine.math.LongUtils;
import irvine.math.z.Z;

/**
 * Meet-in-the-middle search for square roots with square digits in {0,d,9}.
 * @author Gregory Morse
 */
public final class TridigitalSquareSearch {

  private final int[] mDigits;
  private final boolean[] mAllowed = new boolean[10];
  private final TreeSet<Z> mRoots = new TreeSet<>();
  private final int mBlock;
  private final int mHalf;
  private final long mScale;
  private final int[] mIndex;
  private final boolean[] mMiddle;
  private final int[][] mTargets = new int[2][];
  private long mLast;
  private int[] mQuotients;

  private static long power(final int n) {
    long v = 1;
    for (int k = 0; k < n; ++k) {
      v *= 10;
    }
    return v;
  }

  private TridigitalSquareSearch(final int digit, final int width) {
    mDigits = new int[] {0, digit, 9};
    for (final int d : mDigits) {
      mAllowed[d] = true;
    }
    mScale = power(width);
    mBlock = (int) power((width + 1) / 2);
    mHalf = mBlock / 2;
    mIndex = new int[mHalf + 1];
    mMiddle = new boolean[(int) (mScale / mBlock)];
    for (int i = 0; i < mMiddle.length; ++i) {
      mMiddle[i] = allowed(i);
    }
    for (int parity = 0; parity < 2; ++parity) {
      int count = 0;
      for (int i = parity; i < mBlock; i += 2) {
        if (allowed(i)) {
          ++count;
        }
      }
      mTargets[parity] = new int[count];
      for (int i = parity; i < mBlock; i += 2) {
        if (allowed(i)) {
          mTargets[parity][--count] = i;
        }
      }
    }
  }

  private boolean allowed(final int n) {
    for (int t = n; t != 0; t /= 10) {
      if (!mAllowed[t % 10]) {
        return false;
      }
    }
    return true;
  }

  // For a root a*M+b, the leading digits of its square determine a
  // short interval for a. Round both product and square root outwards.
  private void prefixes(final long p, final int left, final long scale) {
    if (left > 0) {
      for (final int d : mDigits) {
        if (p != 0 || d != 0) {
          prefixes(10 * p + d, left - 1, scale);
        }
      }
      return;
    }
    final long lo = (long) Math.nextDown(Math.sqrt(Math.nextDown((double) p * scale)));
    final long hi = (long) Math.nextUp(Math.sqrt(Math.nextUp((double) (p + 1) * scale)));
    for (long a = Math.max(lo, mLast + 1); a <= hi; ++a) {
      final int r = (int) (a % mHalf);
      if (mQuotients == null) {
        ++mIndex[r];
      } else {
        mQuotients[--mIndex[r]] = Math.toIntExact(a / mHalf);
      }
    }
    mLast = hi;
  }

  private void high(final int length) {
    mLast = 0;
    for (int k = 1; k <= length; ++k) {
      final int width = k / 2 + 1;
      prefixes(0, width, power(k - width));
    }
  }

  private void check(final long a, final long b) {
    final Z root = Z.valueOf(a).multiply(mScale).add(b);
    final String square = root.square().toString();
    for (int k = 0; k < square.length(); ++k) {
      if (!mAllowed[square.charAt(k) - '0']) {
        return;
      }
    }
    mRoots.add(root);
  }

  // The next block of digits is 2*a*b + floor(b^2/M) modulo M.
  // Since b is coprime to 10, each target fixes a mod mHalf.
  private void join(final long b, final long carry) {
    final long inv = LongUtils.modInverse(b, mHalf);
    final long lo = b % mBlock;
    final long hi = b / mBlock;
    final long c = carry % mBlock;
    for (final int target : mTargets[(int) (c & 1)]) {
      final int r = (int) Math.floorMod((target - c) / 2 * inv, (long) mHalf);
      final long base = 2L * r * hi + (2L * r * lo + carry) / mBlock;
      for (int j = mIndex[r]; j < mIndex[r + 1]; ++j) {
        final int t = mQuotients[j];
        if (mMiddle[(int) ((base + t * lo) % mMiddle.length)]) {
          check((long) t * mHalf + r, b);
        }
      }
    }
  }

  // Lift b one digit at a time, keeping floor(b^2/m) exactly.
  private void low(final long b, final long m, final long carry) {
    if (m == mScale) {
      join(b, carry);
      return;
    }
    for (int d = m == 1 ? 1 : 0; d < 10; ++d) {
      final long v = carry + 2 * b * d + d * d * m;
      if (mAllowed[(int) (v % 10)]) {
        low(b + d * m, 10 * m, v / 10);
      }
    }
  }

  private Z find(final long index, final int length) {
    // Count, then fill the contiguous buckets of a by residue.
    mIndex[0] = 1;
    high(length);
    for (int i = 1; i <= mHalf; ++i) {
      mIndex[i] += mIndex[i - 1];
    }
    mQuotients = new int[mIndex[mHalf]];
    mQuotients[--mIndex[0]] = 0;
    high(length);
    low(0, 1, 0);
    if (mRoots.size() < index) {
      throw new UnsupportedOperationException("search bound exceeded");
    }
    for (int k = 1; k < index; ++k) {
      mRoots.pollFirst();
    }
    return mRoots.first();
  }

  /**
   * Find the n-th positive root whose square uses only 0, digit and 9
   * and does not end in 0.
   * @param digit either 1 or 8
   * @param n index
   * @return the root
   */
  public static Z root(final int digit, final long n) {
    if (digit != 1 && digit != 8 || n < 1 || n > 4) {
      throw new UnsupportedOperationException("no further terms known");
    }
    final int width = n <= 2 ? 2 : n == 3 ? 10 : 13;
    return new TridigitalSquareSearch(digit, width).find(n, 2 * width + 1);
  }
}
