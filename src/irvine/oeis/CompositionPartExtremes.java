package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts compositions by length, extremal part sizes, and their multiplicities.
 * @author Gregory Morse
 */
public final class CompositionPartExtremes {

  /** Which extremal part sizes are specified. */
  public enum Extremum {
    /** Smallest part. */
    MINIMUM,
    /** Largest part. */
    MAXIMUM,
    /** Both smallest and largest parts. */
    BOTH
  }

  /** Tests on the length and the specified extremal part sizes. */
  public enum Relation {
    /** The extremal size divides the length. */
    DIVIDES_LENGTH,
    /** The length divides the extremal size. */
    MULTIPLE_OF_LENGTH,
    /** The length and the relevant sizes are pairwise coprime. */
    COPRIME,
    /** Every pair has a nontrivial common divisor. */
    NOT_COPRIME
  }

  // For a fixed part p, count words over parts >=p or <=p. In the
  // signed series a part equal to p receives weight -1 instead of +1.
  private static final class PartSeries {
    private final int mPart;
    private final boolean mMinimum;
    private final boolean mSigned;
    private final List<Z> mValues = new ArrayList<>(Collections.singletonList(Z.ONE));

    private PartSeries(final int part, final boolean minimum, final boolean signed) {
      mPart = part;
      mMinimum = minimum;
      mSigned = signed;
    }

    private Z previous(final int n) {
      return n < 0 ? Z.ZERO : mValues.get(n);
    }

    private Z coefficient(final int degree) {
      // F = 1/(1-P) with P the signed or unsigned sum of allowed
      // monomials. Multiplying above and below by 1-x gives a sparse recurrence.
      while (mValues.size() <= degree) {
        final int n = mValues.size();
        final Z value;
        if (mMinimum) {
          value = mSigned
            ? previous(n - 1).subtract(previous(n - mPart)).add(previous(n - mPart - 1).multiply2())
            : previous(n - 1).add(previous(n - mPart));
        } else {
          value = mSigned
            ? previous(n - 1).multiply2().subtract(previous(n - mPart).multiply2()).add(previous(n - mPart - 1))
            : previous(n - 1).multiply2().subtract(previous(n - mPart - 1));
        }
        mValues.add(n == 1 ? value.subtract(1) : value);
      }
      return mValues.get(degree);
    }
  }

  private final List<Z[]> mBinomial = new ArrayList<>(Collections.singletonList(new Z[] {Z.ONE}));
  private final List<PartSeries> mMin = new ArrayList<>();
  private final List<PartSeries> mMinSigned = new ArrayList<>();
  private final List<PartSeries> mMax = new ArrayList<>();
  private final List<PartSeries> mMaxSigned = new ArrayList<>();

  private Z choose(final int n, final int k) {
    while (mBinomial.size() <= n) {
      final Z[] previous = mBinomial.get(mBinomial.size() - 1);
      final Z[] row = new Z[previous.length + 1];
      row[0] = Z.ONE;
      row[previous.length] = Z.ONE;
      for (int j = 1; j < previous.length; ++j) {
        row[j] = previous[j - 1].add(previous[j]);
      }
      mBinomial.add(row);
    }
    return mBinomial.get(n)[k];
  }

  // Shift each part down by lo, then exclude parts exceeding hi-lo.
  private Z bounded(final int n, final int length, final int lo, final int hi) {
    if (length == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    if (lo > hi || length > n / lo || (long) length * hi < n) {
      return Z.ZERO;
    }
    if (lo == hi) {
      return Z.ONE;
    }
    final int slack = n - length * lo;
    final int width = hi - lo + 1;
    Z result = Z.ZERO;
    for (int j = 0, left = slack; j <= length && left >= 0; ++j, left -= width) {
      final Z term = choose(length, j).multiply(choose(left + length - 1, length - 1));
      result = (j & 1) == 0 ? result.add(term) : result.subtract(term);
    }
    return result;
  }

  private static Z words(final List<PartSeries> series, final int n, final int p, final boolean minimum, final boolean signed) {
    while (series.size() < p) {
      series.add(new PartSeries(series.size() + 1, minimum, signed));
    }
    return series.get(p - 1).coefficient(n);
  }

  /**
   * Count compositions with a given smallest part.
   * @param n total
   * @param p smallest part
   * @return the count
   */
  public Z minimum(final int n, final int p) {
    return words(mMin, n, p, true, false).subtract(words(mMin, n, p + 1, true, false));
  }

  /**
   * Count compositions whose extremal part occurs an odd number of times.
   * @param n total
   * @param minimum true to use the smallest part, false to use the largest
   * @return the count
   */
  public Z oddMultiplicity(final int n, final boolean minimum) {
    final List<PartSeries> plain = minimum ? mMin : mMax;
    final List<PartSeries> signed = minimum ? mMinSigned : mMaxSigned;
    Z twiceOdd = Z.ZERO;
    for (int p = 1; p <= n; ++p) {
      twiceOdd = twiceOdd.add(words(plain, n, p, minimum, false)).subtract(words(signed, n, p, minimum, true));
    }
    return twiceOdd.divide2();
  }

  /**
   * Count compositions whose first part is largest, including tied maxima.
   * @param n total
   * @param length number of parts
   * @return the count
   */
  public Z firstLargest(final int n, final int length) {
    Z result = Z.ZERO;
    for (int first = (n - 1) / length + 1; first <= n - length + 1; ++first) {
      result = result.add(bounded(n - first, length - 1, 1, first));
    }
    return result;
  }

  private static boolean accepts(final int length, final int part, final Relation relation) {
    switch (relation) {
      case DIVIDES_LENGTH:
        return length % part == 0;
      case MULTIPLE_OF_LENGTH:
        return part % length == 0;
      case COPRIME:
        return Functions.GCD.i(length, part) == 1;
      default:
        return Functions.GCD.i(length, part) != 1;
    }
  }

  private Z both(final int n, final int length, final Relation relation) {
    Z sum = Z.ZERO;
    for (int lo = 1; lo <= n / length; ++lo) {
      if (accepts(length, lo, relation)) {
        final int limit = n - (length - 1) * lo;
        for (int hi = (n - lo - 1) / (length - 1) + 1; hi <= limit; ++hi) {
          if (accepts(length, hi, relation) && accepts(lo, hi, relation)) {
            sum = sum.add(bounded(n, length, lo, hi)).subtract(bounded(n, length, lo + 1, hi))
              .subtract(bounded(n, length, lo, hi - 1)).add(bounded(n, length, lo + 1, hi - 1));
          }
        }
      }
    }
    return sum;
  }

  /**
   * Count compositions satisfying a relation between length and extremal sizes.
   * @param n positive total
   * @param extremum relevant extremal sizes
   * @param relation condition to impose
   * @return the count
   */
  public Z byLength(final int n, final Extremum extremum, final Relation relation) {
    Z sum = accepts(1, n, relation) && (extremum != Extremum.BOTH || accepts(n, n, relation)) ? Z.ONE : Z.ZERO;
    for (int length = 2; length <= n; ++length) {
      switch (extremum) {
        case MINIMUM:
          for (int p = 1; p <= n / length; ++p) {
            if (accepts(length, p, relation)) {
              sum = sum.add(bounded(n, length, p, n)).subtract(bounded(n, length, p + 1, n));
            }
          }
          break;
        case MAXIMUM:
          for (int p = (n - 1) / length + 1; p <= n - length + 1; ++p) {
            if (accepts(length, p, relation)) {
              sum = sum.add(bounded(n, length, 1, p)).subtract(bounded(n, length, 1, p - 1));
            }
          }
          break;
        default:
          sum = sum.add(both(n, length, relation));
          break;
      }
    }
    return sum;
  }

  /**
   * Function of the total suitable for a sequence starting at 1.
   * @param extremum relevant extremal sizes
   * @param relation condition to impose
   * @param complement true to count the compositions failing the condition
   * @return the counting function
   */
  public static Function<Long, Z> lengthFilter(final Extremum extremum, final Relation relation, final boolean complement) {
    final CompositionPartExtremes counts = new CompositionPartExtremes();
    return n -> {
      final int k = Math.toIntExact(n);
      final Z value = counts.byLength(k, extremum, relation);
      return complement ? Z.ONE.shiftLeft(k - 1).subtract(value) : value;
    };
  }

  /**
   * Count odd or positive even multiplicities of the extremal part.
   * @param minimum true to use the smallest part, false to use the largest
   * @param even true to count even multiplicities
   * @return the counting function for positive totals
   */
  public static Function<Long, Z> parityFilter(final boolean minimum, final boolean even) {
    final CompositionPartExtremes counts = new CompositionPartExtremes();
    return n -> {
      final int k = Math.toIntExact(n);
      final Z value = counts.oddMultiplicity(k, minimum);
      return even ? Z.ONE.shiftLeft(k - 1).subtract(value) : value;
    };
  }
}
