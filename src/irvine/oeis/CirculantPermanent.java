package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a000.A000166;

/**
 * Counts cyclically bounded derangements and computes other circulant permanents.
 * @author Gregory Morse
 */
public class CirculantPermanent extends A000166 {

  private final int mDisplacement;

  /**
   * Count derangements moving each element at most the given cyclic distance.
   * @param displacement maximum cyclic distance
   */
  protected CirculantPermanent(final int displacement) {
    mDisplacement = displacement;
  }

  private static final class Ryser {
    private final Z[] mRow;
    private final int mN;
    private final int[] mWord;
    private final boolean mBinary;
    private final long mWeights;
    private final long mMask;
    private Z mSum = Z.ZERO;
    private long mSmallSum = 0;

    private Ryser(final Z[] row) {
      mRow = row;
      mN = row.length;
      mWord = new int[mN + 1];
      boolean binary = mN <= 63;
      long weights = 0;
      for (int j = 0; j < mN && binary; ++j) {
        if (row[j].isOne()) {
          weights |= 1L << j;
        } else if (!row[j].isZero()) {
          binary = false;
        }
      }
      mBinary = binary;
      mWeights = weights;
      mMask = (1L << mN) - 1;
    }

    private long rotate(final long bits) {
      return ((bits << 1) & mMask) | (bits >>> (mN - 1));
    }

    private Z product(final long selected) {
      Z result = Z.ONE;
      if (mBinary) {
        long bits = selected;
        for (int r = 0; r < mN && !result.isZero(); ++r) {
          result = result.multiply(Long.bitCount(bits & mWeights));
          bits = rotate(bits);
        }
      } else {
        for (int r = 0; r < mN && !result.isZero(); ++r) {
          Z sum = Z.ZERO;
          for (int j = 0; j < mN; ++j) {
            if (mWord[j + 1] != 0) {
              sum = sum.add(mRow[Math.floorMod(j - r, mN)]);
            }
          }
          result = result.multiply(sum);
        }
      }
      return result;
    }

    private void term(final int period, final int ones, final long selected) {
      final boolean positive = ((mN - ones) & 1) == 0;
      if (mBinary && mN <= 13) {
        // Even the sum of absolute contributions is at most 2^n * n^n.
        long bits = selected;
        long prod = period;
        for (int r = 0; r < mN && prod != 0; ++r) {
          prod *= Long.bitCount(bits & mWeights);
          bits = rotate(bits);
        }
        mSmallSum += positive ? prod : -prod;
      } else {
        mSum = mSum.signedAdd(positive, product(selected).multiply(period));
      }
    }

    private void enumerate(final int pos, final int period, final int ones, final long selected) {
      if (pos > mN) {
        if (mN % period == 0 && ones > 0) {
          term(period, ones, selected);
        }
        return;
      }
      // One representative per rotation orbit of binary indicator words.
      final int copy = mWord[pos - period];
      final long bit = mBinary ? 1L << (pos - 1) : 0;
      mWord[pos] = copy;
      enumerate(pos + 1, period, ones + copy, selected | (copy == 0 ? 0 : bit));
      if (copy == 0) {
        mWord[pos] = 1;
        enumerate(pos + 1, pos, ones + 1, selected | bit);
      }
    }

    private Z permanent() {
      enumerate(1, 1, 0, 0);
      return mSum.add(mSmallSum);
    }
  }

  /**
   * Permanent of the right circulant with the given first row.
   * @param row first row
   * @return the permanent
   */
  public static Z permanent(final Z[] row) {
    return row.length == 0 ? Z.ONE : new Ryser(row).permanent();
  }

  static Z[] digits(final long n) {
    final String bits = Long.toBinaryString(n);
    final Z[] row = new Z[bits.length()];
    for (int j = 0; j < row.length; ++j) {
      row[j] = bits.charAt(j) == '0' ? Z.ZERO : Z.ONE;
    }
    return row;
  }

  /**
   * Count the circulant permanent of the binary digits.
   * @param n nonnegative integer
   * @return the permanent
   */
  public static Z binaryDigits(final long n) {
    return permanent(digits(n));
  }

  /**
   * Circulant permanent with a row of Pell numbers.
   * @param n row length
   * @return the permanent
   */
  public static Z pell(final int n) {
    final Z[] row = new Z[n];
    for (int j = 0; j < n; ++j) {
      row[j] = Functions.PELL.z(j);
    }
    return permanent(row);
  }

  /**
   * Circulant permanent with a row of consecutive cubes.
   * @param n row length
   * @return the permanent
   */
  public static Z cubes(final int n) {
    final Z[] row = new Z[n];
    for (int j = 0; j < n; ++j) {
      row[j] = Z.valueOf(j).pow(3);
    }
    return permanent(row);
  }

  /**
   * Permanent of the circulant of one row of Pascal's triangle.
   * @param n row number of Pascal's triangle
   * @return the permanent
   */
  public static Z binomialRow(final int n) {
    final Z[] row = new Z[n + 1];
    for (int j = 0; j <= n; ++j) {
      row[j] = Binomial.binomial(n, j);
    }
    return permanent(row);
  }

  private Z bounded(final int n) {
    final Z[] row = new Z[n];
    row[0] = Z.ZERO;
    for (int j = 1; j < n; ++j) {
      row[j] = j <= mDisplacement || n - j <= mDisplacement ? Z.ONE : Z.ZERO;
    }
    return permanent(row);
  }

  @Override
  public Z a(final long n) {
    return n <= 2L * mDisplacement + 1 ? super.a(n) : bounded(Math.toIntExact(n));
  }

  @Override
  public Z next() {
    final Z unbounded = super.next();
    return mN <= 2L * mDisplacement + 1 ? unbounded : bounded(mN);
  }
}
