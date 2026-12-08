package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.LongBinaryOperator;

import irvine.math.z.Z;

/**
 * Enumerates rows formed from partitions into arithmetic progressions of positive parts.
 * @author Gregory Morse
 */
public class ProgressionPartitionRows extends Sequence1 {
  /** Contents of a row. */
  public enum Row {
    /** Existence by length. */
    INDICATORS,
    /** Existence by odd length. */
    ODD_INDICATORS,
    /** Total of the parts by odd length. */
    ODD_TOTALS,
    /** Parts in increasing order of progression length. */
    PARTS,
    /** Parts with the row reversed. */
    REVERSED_PARTS,
    /** Parts in progressions of odd length. */
    ODD_PARTS,
    /** Smallest part of each progression. */
    MINIMA,
    /** Largest part of each progression. */
    MAXIMA,
    /** Smallest parts followed by the corresponding odd divisors in reverse order. */
    MINIMA_AND_ODD_DIVISORS,
    /** Largest parts followed by the corresponding odd divisors in reverse order. */
    MAXIMA_AND_ODD_DIVISORS,
    /** Corresponding odd divisors in decreasing progression length. */
    ODD_DIVISORS
  }

  private final int mDifference;
  private final Row mMode;
  private List<Z> mValues = Collections.emptyList();
  private int mIndex;
  private long mN;

  /**
   * Construct the sequence.
   * @param difference consecutive difference of the parts
   * @param mode contents of a row
   */
  public ProgressionPartitionRows(final int difference, final Row mode) {
    mDifference = difference;
    mMode = mode;
  }

  /**
   * Smallest part of a candidate progression.
   * @param n total of all the parts
   * @param length number of parts
   * @param difference common difference
   * @return smallest part, or zero when no such progression exists
   */
  public static long first(final long n, final long length, final long difference) {
    final long total = n - difference * length * (length - 1) / 2;
    return total >= length && total % length == 0 ? total / length : 0;
  }

  /**
   * Sum a statistic over positive consecutive-part progressions.
   * @param n total of all the parts
   * @param weight statistic applied to the first part and length
   * @return sum of the statistic
   */
  public static long sum(final long n, final LongBinaryOperator weight) {
    long result = 0;
    for (long k = 1; k * (k + 1) / 2 <= n; ++k) {
      final long first = first(n, k, 1);
      if (first != 0) {
        result += weight.applyAsLong(first, k);
      }
    }
    return result;
  }

  private List<Z> row(final long n) {
    final boolean odd = mMode == Row.ODD_INDICATORS || mMode == Row.ODD_TOTALS || mMode == Row.ODD_PARTS;
    final List<Z> values = new ArrayList<>();
    final List<Z> divisors = new ArrayList<>();
    for (long k = 1; k + mDifference * k * (k - 1) / 2 <= n; k += odd ? 2 : 1) {
      final long low = first(n, k, mDifference);
      if (mMode == Row.INDICATORS || mMode == Row.ODD_INDICATORS || mMode == Row.ODD_TOTALS) {
        values.add(low == 0 ? Z.ZERO : Z.valueOf(mMode == Row.ODD_TOTALS ? n : 1));
      } else if (low != 0) {
        final long high = low + (k - 1) * mDifference;
        switch (mMode) {
          case MINIMA:
          case MINIMA_AND_ODD_DIVISORS:
            values.add(Z.valueOf(low));
            break;
          case MAXIMA:
          case MAXIMA_AND_ODD_DIVISORS:
            values.add(Z.valueOf(high));
            break;
          case ODD_DIVISORS:
            break;
          default:
            for (long j = k - 1; j >= 0; --j) {
              values.add(Z.valueOf(low + j * mDifference));
            }
            break;
        }
        if (mMode == Row.ODD_DIVISORS || mMode == Row.MINIMA_AND_ODD_DIVISORS || mMode == Row.MAXIMA_AND_ODD_DIVISORS) {
          // The odd divisor is the length when odd, otherwise the sum
          // of the endpoints. These rows mirror the list of odd divisors.
          divisors.add(Z.valueOf((k & 1) == 1 ? k : low + high));
        }
      }
    }
    Collections.reverse(divisors);
    values.addAll(divisors);
    if (mMode == Row.REVERSED_PARTS) {
      Collections.reverse(values);
    }
    return values;
  }

  @Override
  public Z next() {
    if (mIndex == mValues.size()) {
      mValues = row(++mN);
      mIndex = 0;
    }
    return mValues.get(mIndex++);
  }
}
