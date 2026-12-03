package irvine.oeis;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntUnaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts bounded uniform-margin matrices using power sums when a margin is small.
 * @author Gregory Morse
 */
public class SmallMarginMatrix extends AbstractSequence {

  private static final long SLOT_LIMIT = 1500000;
  private static final long WORK_LIMIT = 1000000000;

  private static final class Term {
    private final int mTwo;
    private final int mThree;
    private final int mFour;
    private final Z mCoefficient;

    private Term(final int two, final int three, final int four, final Z coefficient) {
      mTwo = two;
      mThree = three;
      mFour = four;
      mCoefficient = coefficient;
    }
  }

  private static final class Table {
    private final int mTwos;
    private final int mThrees;
    private final int mFours;
    private final Z[] mCoefficients;

    private Table(final int twos, final int threes, final int fours) {
      mTwos = twos;
      mThrees = threes;
      mFours = fours;
      mCoefficients = new Z[twos * threes * fours];
    }

    private int index(final int two, final int three, final int four) {
      return (four * mThrees + three) * mTwos + two;
    }

    private Z get(final int two, final int three, final int four) {
      return two < mTwos && three < mThrees && four < mFours ? mCoefficients[index(two, three, four)] : null;
    }
  }

  private static final class Power {
    private final boolean mRow;
    private List<Term> mBase;
    private Table mTable;
    private int mDegree;
    private int mMargin;
    private int mBound;
    private int mExponent;
    private int mTwo;
    private int mThree;
    private int mFour;

    private Power(final boolean row) {
      mRow = row;
    }

    private void reset() {
      mBase = null;
      mTable = null;
    }

    private static long adjustedPower(final int i, final int bound) {
      return i % (bound + 1L) == 0 ? -bound : 1;
    }

    private void init(final int degree, final int margin, final int bound, final Z[] factorial) {
      mDegree = degree;
      mMargin = margin;
      mBound = bound;
      mExponent = 0;
      mTwo = degree / 2;
      mThree = margin >= 3 ? degree / 3 : 0;
      mFour = margin >= 4 ? degree / 4 : 0;
      mBase = new ArrayList<>();
      final Z[] weight = {Z.ZERO, Z.ONE, Z.valueOf(adjustedPower(2, bound)),
        Z.valueOf(adjustedPower(3, bound)), Z.valueOf(adjustedPower(4, bound))};
      for (int d = 0; d <= mFour; ++d) {
        for (int c = 0; c <= mThree && 4 * d + 3 * c <= degree; ++c) {
          for (int b = 0; b <= mTwo && 4 * d + 3 * c + 2 * b <= degree; ++b) {
            final int a = degree - 4 * d - 3 * c - 2 * b;
            Z denominator = factorial[a].multiply(factorial[b]).multiply(factorial[c]).multiply(factorial[d]);
            if (mRow) {
              denominator = denominator.multiply(Z.TWO.pow(b)).multiply(Z.THREE.pow(c)).multiply(Z.FOUR.pow(d));
            }
            final Z coefficient = factorial[degree].divide(denominator);
            mBase.add(new Term(b, c, d, mRow ? coefficient.multiply(weight[2].pow(b))
              .multiply(weight[3].pow(c)).multiply(weight[4].pow(d)) : coefficient));
          }
        }
      }
      mTable = new Table(1, 1, 1);
      mTable.mCoefficients[0] = Z.ONE;
    }

    private Table raise(final int degree, final int margin, final int bound, final int exponent, final Z[] factorial) {
      if (mTable == null || mDegree != degree || mMargin != margin || mBound != bound || mExponent > exponent) {
        init(degree, margin, bound, factorial);
      }
      while (mExponent < exponent) {
        ++mExponent;
        final Table old = mTable;
        final Table next = new Table(mExponent * mTwo + 1, mExponent * mThree + 1, mExponent * mFour + 1);
        final int[] shifts = new int[mBase.size()];
        for (int i = 0; i < shifts.length; ++i) {
          final Term term = mBase.get(i);
          shifts[i] = next.index(term.mTwo, term.mThree, term.mFour);
        }
        for (int d = 0; d < old.mFours; ++d) {
          for (int c = 0; c < old.mThrees; ++c) {
            final int from = old.index(0, c, d);
            final int to = next.index(0, c, d);
            for (int b = 0; b < old.mTwos; ++b) {
              final Z value = old.mCoefficients[from + b];
              if (value != null && !value.isZero()) {
                for (int i = 0; i < shifts.length; ++i) {
                  final int index = to + b + shifts[i];
                  final Z factor = mBase.get(i).mCoefficient;
                  final Z add = Z.ONE.equals(factor) ? value : value.multiply(factor);
                  final Z previous = next.mCoefficients[index];
                  next.mCoefficients[index] = previous == null ? add : previous.add(add);
                }
              }
            }
          }
        }
        mTable = next;
      }
      return mTable;
    }
  }

  private final int mBound;
  private final IntUnaryOperator mHeight;
  private final IntUnaryOperator mWidth;
  private final IntUnaryOperator mRowSum;
  private final IntUnaryOperator mColumnSum;
  private final Power mRows = new Power(true);
  private final Power mColumns = new Power(false);
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param bound maximum entry
   * @param height row count as a function of the index
   * @param width column count as a function of the index
   * @param rowSum uniform row sum as a function of the index
   * @param columnSum uniform column sum as a function of the index
   */
  protected SmallMarginMatrix(final int offset, final int bound, final IntUnaryOperator height, final IntUnaryOperator width,
                              final IntUnaryOperator rowSum, final IntUnaryOperator columnSum) {
    super(offset);
    mN = offset - 1;
    mBound = bound;
    mHeight = height;
    mWidth = width;
    mRowSum = rowSum;
    mColumnSum = columnSum;
  }

  private static long slots(final int count, final int degree, final int margin) {
    long v = 1;
    for (int i = 2; i <= margin; ++i) {
      v *= (long) count * (degree / i) + 1;
      if (v > SLOT_LIMIT) {
        return SLOT_LIMIT + 1;
      }
    }
    return v;
  }

  private static boolean usePowerSums(final int height, final int width, final int rowSum, final int columnSum) {
    if (rowSum < 2 || rowSum > 4 || (long) height * rowSum > 5000) {
      return false;
    }
    final long rows = slots(height, rowSum, rowSum);
    final long columns = slots(width, columnSum, rowSum);
    return rows <= SLOT_LIMIT && columns <= SLOT_LIMIT
      && columns * slots(1, columnSum, rowSum) <= WORK_LIMIT;
  }

  Z count(final int height, final int width, final int rowSum, final int columnSum, final int bound) {
    if (height <= 0 || width <= 0 || rowSum <= 0 || columnSum <= 0 || (long) height * rowSum != (long) width * columnSum
      || rowSum >= (long) width * bound || columnSum >= (long) height * bound) {
      return UniformMarginMatrix.count(height, width, rowSum, columnSum, bound);
    }
    if (2L * rowSum > (long) width * bound) {
      return count(height, width, Math.multiplyExact(width, bound) - rowSum, Math.multiplyExact(height, bound) - columnSum, bound);
    }
    if (rowSum > columnSum) {
      return count(width, height, columnSum, rowSum, bound);
    }
    if (!usePowerSums(height, width, rowSum, columnSum)) {
      mRows.reset();
      mColumns.reset();
      return UniformMarginMatrix.count(height, width, rowSum, columnSum, bound);
    }
    final int total = height * rowSum;
    final Z[] factorial = new Z[total + 1];
    factorial[0] = Z.ONE;
    for (int a = 1; a < factorial.length; ++a) {
      factorial[a] = factorial[a - 1].multiply(a);
    }
    final Table rows = mRows.raise(rowSum, rowSum, bound, height, factorial);
    final Table columns = mColumns.raise(columnSum, rowSum, bound, width, factorial);
    Z result = Z.ZERO;
    for (int d = 0; d < Math.min(rows.mFours, columns.mFours); ++d) {
      for (int c = 0; c < Math.min(rows.mThrees, columns.mThrees); ++c) {
        final Z cd = factorial[c].multiply(factorial[d]);
        for (int b = 0; b < Math.min(rows.mTwos, columns.mTwos); ++b) {
          final Z r = rows.get(b, c, d);
          if (r != null && !r.isZero()) {
            final Z s = columns.get(b, c, d);
            if (s != null) {
              final int a = total - 2 * b - 3 * c - 4 * d;
              result = result.add(r.multiply(s).multiply(factorial[a]).multiply(factorial[b]).multiply(cd));
            }
          }
        }
      }
    }
    // Forget the row and column auxiliary labels used to keep the powers integral.
    return result.divide(Functions.FACTORIAL.z(rowSum).pow(height).multiply(Functions.FACTORIAL.z(columnSum).pow(width)));
  }

  @Override
  public Z next() {
    ++mN;
    return count(mHeight.applyAsInt(mN), mWidth.applyAsInt(mN), mRowSum.applyAsInt(mN), mColumnSum.applyAsInt(mN), mBound);
  }
}
