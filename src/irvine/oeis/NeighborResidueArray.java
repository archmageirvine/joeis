package irvine.oeis;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts rectangular arrays with local conditions on sums of neighboring entries.
 * @author Gregory Morse
 */
public class NeighborResidueArray extends UpperLeftTriangle {

  /** Conditions on the center, the neighboring sums, and the number of neighbors. */
  public enum Rule {
    /** The center differs from the sum of its horizontal and vertical neighbors, modulo q. */
    UNEQUAL_CROSS,
    /** The center equals the sum of its horizontal and vertical neighbors, modulo q. */
    EQUAL_CROSS,
    /** The center equals at least one of the horizontal and vertical sums, modulo q. */
    EQUAL_EITHER_AXIS,
    /** The center equals at least one of the cardinal and diagonal sums, modulo q. */
    EQUAL_CROSS_OR_DIAGONAL,
    /** The center differs from the sum of its diagonal neighbors, modulo q. */
    UNEQUAL_DIAGONAL,
    /** The center differs from the sum of its king-move neighbors, modulo q. */
    UNEQUAL_KING,
    /** The center differs from the average of its horizontal and vertical neighbors. */
    UNEQUAL_AVERAGE,
    /** The average of the center and its horizontal and vertical neighbors is not one. */
    UNEQUAL_CENTER_AVERAGE,
    /** The average of the center and its king-move neighbors is not one. */
    UNEQUAL_KING_CENTER_AVERAGE,
    /** The center differs from the average of its north and west neighbors. */
    UNEQUAL_NW_AVERAGE,
    /** The center differs from the average of its north, west, and northwest neighbors. */
    UNEQUAL_NW_DIAGONAL_AVERAGE
  }

  private final int mAlphabet;
  private final int mModulus;
  private final Rule mRule;
  private final int mDivisor;
  private final int mBits;
  private final int mMask;
  private final boolean mDiagonal;
  private final boolean mBefore;
  private final Map<Integer, Strip> mStrips = new HashMap<>();
  private final Map<Integer, GridResidueKernel> mKernels = new HashMap<>();

  /**
   * Construct the array.
   * @param alphabet number of consecutive entries starting at zero
   * @param modulus modulus for the modular rules
   * @param rule local condition
   * @param divisor divide the count by this integer
   */
  public NeighborResidueArray(final int alphabet, final int modulus, final Rule rule, final int divisor) {
    this(alphabet, modulus, rule, divisor, 1, 1);
  }

  /**
   * Construct the array with specified starting dimensions.
   * @param alphabet number of consecutive entries starting at zero
   * @param modulus modulus for the modular rules
   * @param rule local condition
   * @param divisor divide the count by this integer
   * @param row0 starting height
   * @param col0 starting width
   */
  protected NeighborResidueArray(final int alphabet, final int modulus, final Rule rule, final int divisor, final int row0, final int col0) {
    super(1, row0, col0, -1);
    if (alphabet < 2 || alphabet > 4) {
      throw new IllegalArgumentException();
    }
    mAlphabet = alphabet;
    mModulus = modulus;
    mRule = rule;
    mDivisor = divisor;
    mBits = alphabet == 2 ? 1 : 2;
    mMask = (1 << mBits) - 1;
    mDiagonal = rule == Rule.EQUAL_CROSS_OR_DIAGONAL || rule == Rule.UNEQUAL_DIAGONAL
      || rule == Rule.UNEQUAL_KING || rule == Rule.UNEQUAL_KING_CENTER_AVERAGE;
    mBefore = rule == Rule.UNEQUAL_NW_AVERAGE || rule == Rule.UNEQUAL_NW_DIAGONAL_AVERAGE;
    hasRAM(true);
  }

  private boolean accepts(final int center, final int horizontal, final int vertical, final int diagonal,
                          final int horizontalDegree, final int verticalDegree) {
    final int cross = horizontal + vertical;
    final int degree = horizontalDegree + verticalDegree;
    switch (mRule) {
      case UNEQUAL_CROSS:
        return center != cross % mModulus;
      case EQUAL_CROSS:
        return center == cross % mModulus;
      case EQUAL_EITHER_AXIS:
        return center == horizontal % mModulus || center == vertical % mModulus;
      case EQUAL_CROSS_OR_DIAGONAL:
        return center == cross % mModulus || center == diagonal % mModulus;
      case UNEQUAL_DIAGONAL:
        return center != diagonal % mModulus;
      case UNEQUAL_KING:
        return center != (cross + diagonal) % mModulus;
      case UNEQUAL_AVERAGE:
        return degree == 0 || center * degree != cross;
      case UNEQUAL_CENTER_AVERAGE:
        return center + cross != degree + 1;
      case UNEQUAL_KING_CENTER_AVERAGE:
        return center + cross + diagonal != degree + horizontalDegree * verticalDegree + 1;
      default:
        throw new UnsupportedOperationException();
    }
  }

  @FunctionalInterface
  private interface Digits {
    int at(int distance);
  }

  private final class Strip {
    private final int mWidth;
    private final long mPackedMask;
    private final BigInteger mWideMask;
    private final List<Z> mCounts = new ArrayList<>();
    private PackedProfileCounts mPacked;
    private Map<BigInteger, Z> mWide;

    private Strip(final int width) {
      mWidth = width;
      final int profileDigits = mBefore ? width + 1 : 2 * width + (mDiagonal ? 2 : 0);
      final int profileBits = profileDigits * mBits;
      if (profileBits < Long.SIZE) {
        mPackedMask = (1L << profileBits) - 1;
        mPacked = new PackedProfileCounts();
        mPacked.add(0, 1, null);
        mWideMask = null;
      } else {
        mPackedMask = 0;
        mWideMask = BigInteger.ONE.shiftLeft(profileBits).subtract(BigInteger.ONE);
        mWide = new HashMap<>();
        mWide.put(BigInteger.ZERO, Z.ONE);
      }
    }

    private int packedDigit(final long key, final int distance) {
      return (int) (key >>> ((distance - 1) * mBits)) & mMask;
    }

    private int wideDigit(final BigInteger key, final int distance) {
      return key.shiftRight((distance - 1) * mBits).intValue() & mMask;
    }

    // At column c of the incoming row, complete the window in the preceding
    // row at c for a cross rule, or at c-1 when the lower-right cell is needed.
    private boolean append(final Digits digits, final int row, final int c, final int value) {
      final boolean above = row > 0;
      final boolean left = c > 0;
      if (mBefore) {
        final boolean diagonal = mRule == Rule.UNEQUAL_NW_DIAGONAL_AVERAGE && above && left;
        final int degree = (above ? 1 : 0) + (left ? 1 : 0) + (diagonal ? 1 : 0);
        return degree == 0 || value * degree != (above ? digits.at(mWidth) : 0)
          + (left ? digits.at(1) : 0) + (diagonal ? digits.at(mWidth + 1) : 0);
      }
      if (!above) {
        return true;
      }
      if (!mDiagonal) {
        final boolean right = c + 1 < mWidth;
        return accepts(digits.at(mWidth), (left ? digits.at(mWidth + 1) : 0) + (right ? digits.at(mWidth - 1) : 0),
          (row > 1 ? digits.at(2 * mWidth) : 0) + value, 0, (left ? 1 : 0) + (right ? 1 : 0), row > 1 ? 2 : 1);
      }
      return c == 0 || diagonalWindow(digits, row > 1, c, value);
    }

    private boolean diagonalWindow(final Digits digits, final boolean above, final int c, final int lowerRight) {
      final boolean left = c > 1;
      final boolean right = c < mWidth;
      final int horizontal = (left ? digits.at(mWidth + 2) : 0) + (right ? digits.at(mWidth) : 0);
      final int vertical = (above ? digits.at(2 * mWidth + 1) : 0) + digits.at(1);
      final int diagonal = (left ? (above ? digits.at(2 * mWidth + 2) : 0) + digits.at(2) : 0)
        + (right ? (above ? digits.at(2 * mWidth) : 0) + lowerRight : 0);
      return accepts(digits.at(mWidth + 1), horizontal, vertical, diagonal, (left ? 1 : 0) + (right ? 1 : 0), above ? 2 : 1);
    }

    private boolean bottom(final Digits digits, final boolean above) {
      if (!mBefore) {
        for (int c = 0; c < mWidth; ++c) {
          final int d = mWidth - c;
          final boolean left = c > 0;
          final boolean right = c + 1 < mWidth;
          final int horizontal = (left ? digits.at(d + 1) : 0) + (right ? digits.at(d - 1) : 0);
          final int vertical = above ? digits.at(d + mWidth) : 0;
          final int diagonal = mDiagonal && above
            ? (left ? digits.at(d + mWidth + 1) : 0) + (right ? digits.at(d + mWidth - 1) : 0) : 0;
          if (!accepts(digits.at(d), horizontal, vertical, diagonal, (left ? 1 : 0) + (right ? 1 : 0), above ? 1 : 0)) {
            return false;
          }
        }
      }
      return true;
    }

    private boolean rightBoundary(final Digits digits, final int row, final int col) {
      return !mDiagonal || row == 0 || col + 1 != mWidth || diagonalWindow(digits, row > 1, mWidth, 0);
    }

    private void packedStep(final int row, final int col) {
      final PackedProfileCounts next = new PackedProfileCounts();
      for (int k = 0; k < mPacked.capacity(); ++k) {
        final long count = mPacked.count(k);
        if (count != 0) {
          final long key = mPacked.key(k);
          final Z large = count < 0 ? mPacked.large(key) : null;
          for (int b = 0; b < mAlphabet; ++b) {
            final long shifted = (key << mBits | b) & mPackedMask;
            if (append(d -> packedDigit(key, d), row, col, b) && rightBoundary(d -> packedDigit(shifted, d), row, col)) {
              next.add(shifted, count, large);
            }
          }
        }
      }
      mPacked = next;
    }

    private void wideStep(final int row, final int col) {
      final Map<BigInteger, Z> next = new HashMap<>();
      for (final Map.Entry<BigInteger, Z> e : mWide.entrySet()) {
        final BigInteger key = e.getKey();
        for (int b = 0; b < mAlphabet; ++b) {
          final BigInteger shifted = key.shiftLeft(mBits).or(BigInteger.valueOf(b)).and(mWideMask);
          if (append(d -> wideDigit(key, d), row, col, b) && rightBoundary(d -> wideDigit(shifted, d), row, col)) {
            next.merge(shifted, e.getValue(), Z::add);
          }
        }
      }
      mWide = next;
    }

    private Z finish(final boolean above) {
      Z total = Z.ZERO;
      if (mPacked != null) {
        for (int k = 0; k < mPacked.capacity(); ++k) {
          final long count = mPacked.count(k);
          final long key = mPacked.key(k);
          if (count != 0 && bottom(d -> packedDigit(key, d), above)) {
            total = total.add(count < 0 ? mPacked.large(key) : Z.valueOf(count));
          }
        }
      } else {
        for (final Map.Entry<BigInteger, Z> e : mWide.entrySet()) {
          if (bottom(d -> wideDigit(e.getKey(), d), above)) {
            total = total.add(e.getValue());
          }
        }
      }
      return total;
    }

    private Z count(final int height) {
      while (mCounts.size() < height) {
        final int row = mCounts.size();
        for (int c = 0; c < mWidth; ++c) {
          if (mPacked != null) {
            packedStep(row, c);
          } else {
            wideStep(row, c);
          }
        }
        mCounts.add(finish(row > 0));
      }
      return mCounts.get(height - 1);
    }
  }

  Z transfer(final int width, final int height) {
    return mStrips.computeIfAbsent(width, Strip::new).count(height);
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    final int width = Math.min(i, j);
    final int height = Math.max(i, j);
    final Z count = mModulus == mAlphabet && (mRule == Rule.UNEQUAL_CROSS || mRule == Rule.EQUAL_CROSS)
      ? mKernels.computeIfAbsent(width, w -> new GridResidueKernel(mModulus, w, mRule == Rule.EQUAL_CROSS)).count(height)
      : transfer(width, height);
    return count.divide(mDivisor);
  }
}
