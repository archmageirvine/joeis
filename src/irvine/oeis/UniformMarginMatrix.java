package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntUnaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts bounded integer matrices with uniform row and column sums.
 * The dynamic program groups columns by their remaining sums.
 * @author Gregory Morse
 */
public class UniformMarginMatrix extends AbstractSequence {

  private static final class Histogram {
    private final int[] mCounts;
    private final int mHash;

    private Histogram(final int[] counts) {
      mCounts = counts.clone();
      mHash = Arrays.hashCode(counts);
    }

    @Override
    public int hashCode() {
      return mHash;
    }

    @Override
    public boolean equals(final Object other) {
      return other instanceof Histogram && Arrays.equals(mCounts, ((Histogram) other).mCounts);
    }
  }

  // With binary entries, a row only moves columns from degree j to j - 1.
  // Encode the positive-degree histogram in radix width + 1 when it fits.
  private static final class BinaryCounter {
    private final long mRadix;
    private final long[] mUnit;
    private final int mRowSum;
    private final Map<Long, Z> mCache = new HashMap<>();
    private final Z[][] mBinomial;

    private BinaryCounter(final int width, final long[] unit, final int rowSum) {
      mRadix = width + 1L;
      mUnit = unit;
      mRowSum = rowSum;
      mBinomial = new Z[width + 1][];
      for (int n = 0; n <= width; ++n) {
        mBinomial[n] = new Z[Math.min(rowSum, n) + 1];
        mBinomial[n][0] = Z.ONE;
        for (int k = 1; k < mBinomial[n].length; ++k) {
          mBinomial[n][k] = n == k ? Z.ONE : mBinomial[n - 1][k - 1].add(mBinomial[n - 1][k]);
        }
      }
    }

    private int digit(final long key, final int degree) {
      return (int) (key / mUnit[degree] % mRadix);
    }

    private long move(final int degree, final int take) {
      return (mUnit[degree] - mUnit[degree - 1]) * take;
    }

    private Z count(final int rows, final long key) {
      if (rows <= 1) {
        return Z.ONE;
      }
      final Z already = mCache.get(key);
      if (already != null) {
        return already;
      }
      final int degree = Math.min(rows, mUnit.length - 1);
      final int forced = degree == rows ? digit(key, degree) : 0;
      final int start = degree == rows ? degree - 1 : degree;
      int eligible = 0;
      for (int j = 1; j <= start; ++j) {
        eligible += digit(key, j);
      }
      final Z value = choose(rows, start, eligible, mRowSum - forced, key,
        key - (forced == 0 ? 0 : move(degree, forced)));
      mCache.put(key, value);
      return value;
    }

    private Z choose(final int rows, final int degree, final int eligible, final int needed,
                     final long oldKey, final long newKey) {
      if (needed < 0 || needed > eligible) {
        return Z.ZERO;
      }
      if (needed == 0) {
        return count(rows - 1, newKey);
      }
      final int columns = digit(oldKey, degree);
      final int remaining = eligible - columns;
      Z result = Z.ZERO;
      for (int take = Math.max(0, needed - remaining); take <= Math.min(needed, columns); ++take) {
        final Z suffix = choose(rows, degree - 1, remaining, needed - take, oldKey, newKey - move(degree, take));
        if (!suffix.isZero()) {
          result = result.add(take == 0 || take == columns ? suffix : suffix.multiply(mBinomial[columns][take]));
        }
      }
      return result;
    }
  }

  private static final class Counter {
    private final int mBound;
    private final int mRowSum;
    private final Map<Histogram, Z> mCache = new HashMap<>();

    private Counter(final int bound, final int rowSum) {
      mBound = bound;
      mRowSum = rowSum;
    }

    private Z count(final int rows, final int[] counts) {
      if (rows == 1) {
        for (int j = mBound + 1; j < counts.length; ++j) {
          if (counts[j] != 0) {
            return Z.ZERO;
          }
        }
        return Z.ONE;
      }
      final Histogram h = new Histogram(counts);
      final Z already = mCache.get(h);
      if (already != null) {
        return already;
      }
      final Z computed = new Row(rows, counts).choose(counts.length - 1, mRowSum);
      mCache.put(h, computed);
      return computed;
    }

    private final class Row {
      private final int mRows;
      private final int[] mOld;
      private final int[] mNew;
      private final int[] mMin;
      private final int[] mMax;

      private Row(final int rows, final int[] counts) {
        mRows = rows;
        mOld = counts;
        mNew = new int[counts.length];
        mMin = new int[counts.length + 1];
        mMax = new int[counts.length + 1];
        for (int j = 0; j < counts.length; ++j) {
          mMin[j + 1] = mMin[j] + counts[j] * lower(j);
          mMax[j + 1] = mMax[j] + counts[j] * Math.min(j, mBound);
        }
      }

      private int lower(final int j) {
        return Math.max(0, j - (mRows - 1) * mBound);
      }

      private Z choose(final int j, final int needed) {
        if (j < 0) {
          return needed == 0 ? count(mRows - 1, mNew) : Z.ZERO;
        }
        return place(j, Math.min(j, mBound), mOld[j], needed);
      }

      // Among the remaining columns of old sum j, choose those with entry v.
      private Z place(final int j, final int v, final int columns, final int needed) {
        final int lo = lower(j);
        if (needed < columns * lo + mMin[j] || needed > columns * v + mMax[j]) {
          return Z.ZERO;
        }
        if (v == lo || columns == 0) {
          mNew[j - v] += columns;
          final Z count = choose(j - 1, needed - columns * v);
          mNew[j - v] -= columns;
          return count;
        }
        Z sum = Z.ZERO;
        final int hi = Math.min(columns, (needed - columns * lo - mMin[j]) / (v - lo));
        for (int take = 0; take <= hi; ++take) {
          mNew[j - v] += take;
          final Z rest = place(j, v - 1, columns - take, needed - v * take);
          mNew[j - v] -= take;
          if (!rest.isZero()) {
            sum = sum.add(rest.multiply(Binomial.binomial(columns, take)));
          }
        }
        return sum;
      }
    }
  }

  private final int mBound;
  private final IntUnaryOperator mHeight;
  private final IntUnaryOperator mWidth;
  private final IntUnaryOperator mRowSum;
  private final IntUnaryOperator mColSum;
  private int mN;

  /**
   * Construct a sequence of bounded matrix counts.
   * @param offset first sequence index
   * @param bound maximum entry
   * @param height row count as a function of the index
   * @param width column count as a function of the index
   * @param rowSum uniform row sum as a function of the index
   * @param colSum uniform column sum as a function of the index
   */
  protected UniformMarginMatrix(final int offset, final int bound, final IntUnaryOperator height, final IntUnaryOperator width,
                                final IntUnaryOperator rowSum, final IntUnaryOperator colSum) {
    super(offset);
    mN = offset - 1;
    mBound = bound;
    mHeight = height;
    mWidth = width;
    mRowSum = rowSum;
    mColSum = colSum;
  }

  static Z count(final int height, final int width, final int rowSum, final int colSum, final int bound) {
    if (height == 0 || width == 0) {
      return (height == 0 || rowSum == 0) && (width == 0 || colSum == 0) ? Z.ONE : Z.ZERO;
    }
    if (rowSum < 0 || colSum < 0 || (long) height * rowSum != (long) width * colSum
      || (long) width * bound < rowSum || (long) height * bound < colSum) {
      return Z.ZERO;
    }
    if (rowSum == 0 || rowSum == (long) width * bound) {
      return Z.ONE;
    }
    if (2L * rowSum > (long) width * bound) {
      return count(height, width, Math.multiplyExact(width, bound) - rowSum, Math.multiplyExact(height, bound) - colSum, bound);
    }
    if (colSum > rowSum) {
      return count(width, height, colSum, rowSum, bound);
    }
    if (colSum == 1) {
      return Functions.FACTORIAL.z(width).divide(Functions.FACTORIAL.z(rowSum).pow(height));
    }
    if (bound == 1 && width <= 256 && colSum <= 62) {
      final long[] unit = new long[colSum + 1];
      long next = 1;
      int j = 1;
      while (j <= colSum && next <= Long.MAX_VALUE / (width + 1L)) {
        unit[j++] = next;
        next *= width + 1L;
      }
      if (j > colSum) {
        return new BinaryCounter(width, unit, rowSum).count(height, width * unit[colSum]);
      }
    }
    final int[] hist = new int[colSum + 1];
    hist[colSum] = width;
    return new Counter(bound, rowSum).count(height, hist);
  }

  @Override
  public Z next() {
    ++mN;
    return count(mHeight.applyAsInt(mN), mWidth.applyAsInt(mN), mRowSum.applyAsInt(mN), mColSum.applyAsInt(mN), mBound);
  }
}
