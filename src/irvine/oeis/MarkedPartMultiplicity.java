package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Partition statistics marking part size p when its multiplicity is p plus a fixed shift.
 * @author Gregory Morse
 */
public class MarkedPartMultiplicity extends Sequence0 {

  /** Output from the marked generating function. */
  public enum Mode {
    /** Row n counts partitions by the number of matches. */
    ROWS,
    /** Total number of matches over all partitions of n. */
    TOTAL
  }

  private final int mShift;
  private final Mode mMode;
  private int mN = -1;
  private int mColumn = 0;
  private Z[] mRow = new Z[0];
  private Z[][] mCoefficients = new Z[0][];
  private int mSize = 0;

  /**
   * Construct the sequence.
   * @param shift shift added to part size to get the required multiplicity
   * @param mode output mode
   */
  protected MarkedPartMultiplicity(final int shift, final Mode mode) {
    mShift = shift;
    mMode = mode;
  }

  private int firstPart() {
    return Math.max(1, 1 - mShift);
  }

  private int bound(final int n) {
    long minSum = 0;
    final int start = firstPart();
    for (int p = start; ; ++p) {
      minSum += (long) p * (p + mShift);
      if (minSum > n) {
        return p - start;
      }
    }
  }

  private Z total(final int n) {
    Z result = Z.ZERO;
    for (long p = firstPart(), w; (w = p * (p + mShift)) <= n; ++p) {
      result = result.add(Functions.PARTITIONS.z(n - w)).subtract(Functions.PARTITIONS.z(n - w - p));
    }
    return result;
  }

  private void prepare() {
    mSize = Math.max(16, Math.multiplyExact(mSize, 2));
    final int width = bound(mSize - 1);
    final Z[][] coeff = new Z[width + 1][mSize];
    for (int n = 0; n < mSize; ++n) {
      coeff[0][n] = Functions.PARTITIONS.z(n);
    }
    for (int p = firstPart(), w; (w = p * (p + mShift)) < mSize; ++p) {
      // Relative to the ordinary partition product, marking a part of size p
      // multiplies it by 1 + (y-1)*x^w*(1-x^p).
      for (int k = Math.min(width, p - firstPart() + 1); k > 0; --k) {
        for (int n = w; n < mSize; ++n) {
          final Z pos = coeff[k - 1][n - w];
          final Z neg = n < w + p ? null : coeff[k - 1][n - w - p];
          if (pos != null || neg != null) {
            Z t = coeff[k][n] == null ? Z.ZERO : coeff[k][n];
            if (pos != null) {
              t = t.add(pos);
            }
            if (neg != null) {
              t = t.subtract(neg);
            }
            coeff[k][n] = t;
          }
        }
      }
    }
    mCoefficients = coeff;
  }

  private Z coefficient(final int col, final int bound) {
    Z value = Z.ZERO;
    for (int k = col; k <= bound; ++k) {
      final Z c = mCoefficients[k][mN];
      if (c != null) {
        value = value.signedAdd(((k - col) & 1) == 0, c.multiply(Binomial.binomial(k, col)));
      }
    }
    return value;
  }

  @Override
  public Z next() {
    if (mMode == Mode.TOTAL) {
      return total(++mN);
    }
    if (mColumn == mRow.length) {
      ++mN;
      mColumn = 0;
      if (mN >= mSize) {
        prepare();
      }
      final int bound = bound(mN);
      int max = bound;
      Z last = coefficient(max, bound);
      while (max > 0 && last.isZero()) {
        last = coefficient(--max, bound);
      }
      mRow = new Z[max + 1];
      mRow[max] = last;
      for (int k = 0; k < max; ++k) {
        mRow[k] = coefficient(k, bound);
      }
    }
    return mRow[mColumn++];
  }
}
