package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntBinaryOperator;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts integer partitions by an additive statistic of part multiplicities.
 * @author Gregory Morse
 */
public class PartitionStatisticTriangle extends AbstractSequence {

  private static final class Shift {
    private final int mSize;
    private final int mPlus;
    private final int mMinus;

    private Shift(final int size, final int plus, final int minus) {
      mSize = size;
      mPlus = plus;
      mMinus = minus;
    }
  }

  private final IntBinaryOperator mScore;
  private final IntUnaryOperator mBound;
  private final int mPeriod;
  private final int mIncrease;
  private final int mFirstPart;
  private final int mPartStep;
  private final int mFirstColumn;
  private final boolean mTrim;
  private int mN;
  private int mK;
  private int mLimit = -1;
  private Z[][] mCoefficients;

  /**
   * Create a partition statistic triangle.
   * @param offset sequence offset
   * @param firstRow row number of the first listed term
   * @param firstColumn first column in each row
   * @param partStep 1 for all parts, 2 for odd parts
   * @param period step in the multiplicity to use for the geometric denominator
   * @param increase corresponding step in the statistic
   * @param bound upper bound on the statistic as a function of the weight
   * @param trim whether to omit trailing zero entries
   * @param score contribution of a part of given size and positive multiplicity, or -1 if forbidden
   */
  protected PartitionStatisticTriangle(final int offset, final int firstRow, final int firstColumn, final int partStep,
                                      final int period, final int increase, final IntUnaryOperator bound, final boolean trim,
                                      final IntBinaryOperator score) {
    super(offset);
    mN = firstRow;
    mK = firstColumn - 1;
    mFirstColumn = firstColumn;
    mFirstPart = 1;
    mPartStep = partStep;
    mPeriod = period;
    mIncrease = increase;
    mBound = bound;
    mTrim = trim;
    mScore = score;
  }

  private int score(final int part, final int multiplicity) {
    return multiplicity == 0 ? 0 : mScore.applyAsInt(part, multiplicity);
  }

  private static void shift(final Z[] dest, final Z[] src, final int plus, final int minus) {
    final int max = dest.length - Math.min(plus < 0 ? dest.length : plus, minus < 0 ? dest.length : minus);
    for (int k = 0; k < max; ++k) {
      final Z value = src[k];
      if (value != null && !value.isZero()) {
        if (plus >= 0 && k + plus < dest.length) {
          final int j = k + plus;
          dest[j] = dest[j] == null ? value : dest[j].add(value);
        }
        if (minus >= 0 && k + minus < dest.length) {
          final int j = k + minus;
          dest[j] = dest[j] == null ? value.negate() : dest[j].subtract(value);
        }
      }
    }
  }

  private void build(final int wanted) {
    if (wanted <= mLimit) {
      return;
    }
    mLimit = Math.max(12, wanted + Math.min(96, wanted / 3));
    final int columns = mBound.applyAsInt(mLimit) + 1;
    mCoefficients = new Z[mLimit + 1][columns];
    mCoefficients[0][0] = Z.ONE;
    for (int part = mFirstPart; part <= mLimit; part += mPartStep) {
      final List<Shift> numerator = new ArrayList<>();
      for (int j = 1; j <= mLimit / part; ++j) {
        final int plus = score(part, j);
        final int old = j < mPeriod ? -1 : score(part, j - mPeriod);
        final int minus = old < 0 ? -1 : old + mIncrease;
        if (plus != minus) {
          numerator.add(new Shift(j * part, plus, minus));
        }
      }
      // Multiply once by the numerator, then divide by the geometric denominator.
      for (int n = mLimit; n >= part; --n) {
        for (final Shift term : numerator) {
          if (term.mSize > n) {
            break;
          }
          shift(mCoefficients[n], mCoefficients[n - term.mSize], term.mPlus, term.mMinus);
        }
      }
      final int stride = mPeriod * part;
      for (int n = stride; n <= mLimit; ++n) {
        shift(mCoefficients[n], mCoefficients[n - stride], mIncrease, -1);
      }
    }
  }

  private int lastColumn(final int n) {
    int k = mBound.applyAsInt(n);
    if (mTrim) {
      while (k > mFirstColumn && (mCoefficients[n][k] == null || mCoefficients[n][k].isZero())) {
        --k;
      }
    }
    return k;
  }

  @Override
  public Z next() {
    build(mN);
    if (++mK > lastColumn(mN)) {
      build(++mN);
      mK = mFirstColumn;
    }
    final Z term = mCoefficients[mN][mK];
    return term == null ? Z.ZERO : term;
  }
}
