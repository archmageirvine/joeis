package irvine.oeis.base;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts overlapping occurrences of a binary expansion in binary words.
 * Profiles with the same autocorrelation polynomial have the same counts.
 * @author Gregory Morse
 */
public final class BinaryWordOverlapCounts {

  private static final class Profile {
    private final int mLength;
    private final int mPeriod;
    private final int mLimit;
    private final long mOverlap;
    private final int[] mUnmarked;
    private final int[] mMarked;
    private final Z[][] mRing;
    private final ArrayList<Z[]> mHistory;
    private int mN = -1;

    private Profile(final int length, final long overlap, final int limit) {
      mLength = length;
      mOverlap = overlap;
      mLimit = limit;
      mPeriod = Math.min(length, Long.numberOfTrailingZeros(overlap & ~1L));
      mRing = new Z[length + 1][];
      mHistory = limit < 0 ? null : new ArrayList<>();
      mUnmarked = new int[length + 1];
      mMarked = new int[length + 1];
      for (int d = 1; d <= length; ++d) {
        mUnmarked[d] = coefficient(d) - 2 * coefficient(d - 1) + (d == length ? 1 : 0);
        mMarked[d] = mUnmarked[d] + (d == 1 ? 2 : 0);
      }
    }

    private int coefficient(final int degree) {
      return (int) (mOverlap >>> degree) & 1;
    }

    private Z[] computeRow(final int n) {
      if (n < mLength) {
        return new Z[] {Z.ONE.shiftLeft(n)};
      }
      final int max = 1 + (n - mLength) / mPeriod;
      final Z[] counts = new Z[(mLimit < 0 ? max : Math.min(mLimit, max)) + 1];
      // Cluster marking: a marked cluster starts with x^m(t-1) and
      // appends an overlap from (C-1)(t-1). The word generating function is
      // (C-t(C-1)) / (D-tE), with D=(1-2x)C+x^m and E=D-(1-2x).
      // Neither numerator coefficient survives in row n >= m.
      for (int k = 0; k < counts.length; ++k) {
        Z count = Z.ZERO;
        for (int d = 1; d <= mLength; ++d) {
          final Z[] earlier = mRing[(n - d) % mRing.length];
          if (mUnmarked[d] != 0 && k < earlier.length) {
            count = count.subtract(earlier[k].multiply(mUnmarked[d]));
          }
          if (mMarked[d] != 0 && k > 0 && k <= earlier.length) {
            count = count.add(earlier[k - 1].multiply(mMarked[d]));
          }
        }
        counts[k] = count;
      }
      return counts;
    }

    private Z[] row(final int n) {
      while (mN < n) {
        final Z[] counts = computeRow(++mN);
        mRing[mN % mRing.length] = counts;
        if (mHistory != null) {
          mHistory.add(counts);
        }
      }
      if (mHistory != null) {
        return mHistory.get(n);
      }
      if (n == mN) {
        return mRing[n % mRing.length];
      }
      // A caller asking for an old full histogram should not read a ring slot
      // that could already belong to a newer row.
      throw new IllegalArgumentException("Full histogram lengths must not decrease within a profile");
    }
  }

  private final int mLimit;
  private final Map<Long, Profile> mProfiles = new HashMap<>();

  /**
   * Prepare counts for a fixed highest occurrence number or full histograms.
   * @param limit highest occurrence number to retain, or -1 for full rows with nondecreasing lengths
   */
  public BinaryWordOverlapCounts(final int limit) {
    mLimit = limit;
  }

  /**
   * Return the requested histogram of overlapping occurrences.
   * @param n word length
   * @param k integer whose canonical binary expansion is the pattern
   * @return counts from zero occurrences through the retained maximum
   */
  public Z[] row(final int n, final int k) {
    final String pattern = Integer.toBinaryString(k);
    final int length = pattern.length();
    long overlap = 1;
    for (int d = 1; d < length; ++d) {
      if (pattern.regionMatches(d, pattern, 0, length - d)) {
        overlap |= 1L << d;
      }
    }
    final long profile = (1L << length) | overlap;
    final long coefficients = overlap;
    return mProfiles.computeIfAbsent(profile, v -> new Profile(length, coefficients, mLimit)).row(n);
  }

  /**
   * Return one count, or zero when the desired number is impossible.
   * @param n word length
   * @param pattern pattern as a binary integer
   * @param occurrences desired number of occurrences
   * @return exact count
   */
  public Z count(final int n, final int pattern, final int occurrences) {
    final Z[] counts = row(n, pattern);
    return occurrences < counts.length ? counts[occurrences] : Z.ZERO;
  }
}
