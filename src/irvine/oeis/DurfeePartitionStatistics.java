package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Partition statistics from the square, arm and leg of the Ferrers diagram.
 * @author Gregory Morse
 */
public final class DurfeePartitionStatistics {

  /** Family counted at each Durfee side length. */
  public enum Mode { ALL, ODD, DISTINCT, NO_LEG, NO_SIDE_PART, PART_COUNT, BALANCED_TAILS }

  /** Weight for totals over all side lengths. */
  public enum Weight { COUNT, SIDE, SQUARE_AREA, LEG_AREA, EVEN_SIDE }

  private interface Slice {
    void add(int side, int shift, Z[] coefficients);
  }

  private final Mode mMode;
  private final Weight mWeight;
  private Z[] mTotals = {};
  private Z[][] mSides = {};
  private Z[][] mBounded = {};
  private Z[][] mLegLengths = {};

  /**
   * Create a side-length table.
   * @param mode the objects counted
   */
  public DurfeePartitionStatistics(final Mode mode) {
    this(mode, Weight.COUNT);
  }

  /**
   * Create a weighted total by partition size.
   * @param mode the objects counted
   * @param weight the weight for each side length
   */
  public DurfeePartitionStatistics(final Mode mode, final Weight weight) {
    mMode = mode;
    mWeight = weight;
  }

  private static Z[] zeros(final int limit) {
    final Z[] a = new Z[limit + 1];
    Arrays.fill(a, Z.ZERO);
    return a;
  }

  private static int grow(final int old, final int n) {
    return Math.max(n, Math.addExact(old, old / 2));
  }

  private static void geometric(final Z[] a, final int step) {
    for (int j = step; j < a.length; ++j) {
      a[j] = a[j].add(a[j - step]);
    }
  }

  private static void binomial(final Z[] a, final int step) {
    for (int j = a.length - 1; j >= step; --j) {
      a[j] = a[j].add(a[j - step]);
    }
  }

  private static int oddBase(final int side) {
    return side * (side + 1 - (side & 1));
  }

  private static long distinctBase(final long side) {
    return side * (3 * side - 1) / 2;
  }

  /**
   * Largest possible side for a partition of the specified size.
   * @param n partition size
   * @param mode partition restriction
   * @return the largest side
   */
  public static int sides(final int n, final Mode mode) {
    int k = Functions.SQRT.i(n);
    if (mode == Mode.ODD && oddBase(k) > n) {
      --k;
    } else if (mode == Mode.DISTINCT) {
      while (distinctBase(k) > n) {
        --k;
      }
    }
    return k;
  }

  private void slices(final int limit, final Slice output) {
    final Z[] a = zeros(limit);
    final Z[] length = mMode == Mode.PART_COUNT ? zeros(limit) : null;
    a[0] = Z.ONE;
    final int max = sides(limit, mMode);
    for (int k = 1; k <= max; ++k) {
      final int shift = k * k;
      switch (mMode) {
        case ODD:
          geometric(a, 2 * k);
          if ((k & 1) == 1) {
            geometric(a, k);
          }
          output.add(k, oddBase(k), a);
          break;
        case DISTINCT:
          final int base = (int) distinctBase(k);
          // If the last top row equals k, the leg cannot contain another k.
          output.add(k, base, a);
          geometric(a, k);
          binomial(a, k);
          output.add(k, base + k, a);
          break;
        case NO_LEG:
          geometric(a, k);
          output.add(k, shift, a);
          break;
        case NO_SIDE_PART:
          // All top rows are longer than k, and leg parts are strictly below k.
          geometric(a, k);
          output.add(k, shift + k, a);
          geometric(a, k);
          break;
        case PART_COUNT:
          geometric(a, k);
          geometric(length, k);
          for (int j = k; j <= limit; ++j) {
            length[j] = length[j].add(length[j - k]).add(a[j - k]);
            a[j] = a[j].add(a[j - k]);
          }
          final Z[] total = zeros(limit - shift);
          for (int j = 0; j < total.length; ++j) {
            total[j] = length[j].add(a[j].multiply(k));
          }
          output.add(k, shift, total);
          break;
        case BALANCED_TAILS:
          geometric(a, k);
          final Z[] equal = zeros(limit - shift);
          for (int j = 0; 2 * j < equal.length; ++j) {
            equal[2 * j] = a[j].square();
          }
          output.add(k, shift, equal);
          break;
        default:
          geometric(a, k);
          geometric(a, k);
          output.add(k, shift, a);
          break;
      }
    }
  }

  private Z[] totals(final int limit) {
    final Z[] result = zeros(limit);
    result[0] = mWeight == Weight.COUNT || mWeight == Weight.EVEN_SIDE ? Z.ONE : Z.ZERO;
    slices(limit, (side, shift, coefficients) -> {
      if (mWeight != Weight.EVEN_SIDE || (side & 1) == 0) {
        for (int i = 0; i < coefficients.length && i <= limit - shift; ++i) {
          final Z c = coefficients[i];
          final Z value;
          switch (mWeight) {
            case SIDE:
              value = c.multiply(side);
              break;
            case SQUARE_AREA:
              value = c.multiply((long) side * side);
              break;
            case LEG_AREA:
              // Conjugation swaps the two tails, whose sizes sum to i.
              value = c.multiply(i).divide2();
              break;
            default:
              value = c;
              break;
          }
          result[shift + i] = result[shift + i].add(value);
        }
      }
    });
    return result;
  }

  /**
   * Compute the configured total at one size.
   * @param n partition size
   * @return the total
   */
  public Z a(final long n) {
    if (n >= mTotals.length) {
      mTotals = totals(grow(mTotals.length, Math.toIntExact(n)));
    }
    return mTotals[Math.toIntExact(n)];
  }

  /**
   * Compute a table entry at one size and side length.
   * @param n partition size
   * @param k side length
   * @return the count or part total
   */
  public Z bySide(final int n, final int k) {
    if (k == 0) {
      return n == 0 && mMode != Mode.PART_COUNT ? Z.ONE : Z.ZERO;
    }
    if (k > sides(n, mMode)) {
      return Z.ZERO;
    }
    final int span = mSides.length == 0 ? 0 : mSides[0].length;
    if (n >= span) {
      final int limit = grow(span, n);
      mSides = new Z[sides(limit, mMode) + 1][];
      for (int j = 0; j < mSides.length; ++j) {
        mSides[j] = zeros(limit);
      }
      slices(limit, (side, shift, coefficients) -> {
        final Z[] row = mSides[side];
        for (int i = 0; i < coefficients.length && i <= limit - shift; ++i) {
          row[shift + i] = row[shift + i].add(coefficients[i]);
        }
      });
    }
    return mSides[k][n];
  }

  private void bounded(final int n) {
    final int span = mBounded.length == 0 ? 0 : mBounded[0].length;
    if (n >= span) {
      final int limit = grow(span, n);
      mBounded = new Z[sides(limit, Mode.ALL) + 1][];
      mBounded[0] = zeros(limit);
      mBounded[0][0] = Z.ONE;
      for (int k = 1; k < mBounded.length; ++k) {
        mBounded[k] = mBounded[k - 1].clone();
        geometric(mBounded[k], k);
      }
    }
  }

  /**
   * Count partitions with a leg of the specified area.
   * @param n partition size
   * @param area leg area
   * @return the count
   */
  public Z legArea(final int n, final int area) {
    bounded(n);
    Z total = Z.ZERO;
    for (int k = 1; (long) k * k <= n - area; ++k) {
      final Z[] p = mBounded[k];
      total = total.add(p[area].multiply(p[n - k * k - area]));
    }
    return total;
  }

  /**
   * Count partitions with a leg of the specified length.
   * @param n partition size
   * @param length number of rows below the Durfee square
   * @return the count
   */
  public Z legLength(final int n, final int length) {
    if (n >= mLegLengths.length) {
      final int limit = grow(mLegLengths.length, n);
      mLegLengths = new Z[limit + 1][];
      final Z[][] tails = new Z[limit + 1][];
      for (int j = 0; j <= limit; ++j) {
        mLegLengths[j] = zeros(j);
        tails[j] = zeros(limit);
      }
      tails[0][0] = Z.ONE;
      for (int k = 1; (long) k * k <= limit; ++k) {
        final int shift = k * k;
        for (int r = 0; r <= limit - shift; ++r) {
          final Z[] row = tails[r];
          geometric(row, k); // arm admits the new part k
          if (r > 0) {
            for (int j = k; j <= limit - shift; ++j) {
              row[j] = row[j].add(tails[r - 1][j - k]); // add one more part k to the leg
            }
          }
          for (int j = r; j <= limit - shift; ++j) {
            mLegLengths[shift + j][r] = mLegLengths[shift + j][r].add(row[j]);
          }
        }
      }
      mLegLengths[0][0] = Z.ONE;
    }
    return mLegLengths[n][length];
  }

  /**
   * Count partitions with the indicated multiplicity of the side as a part.
   * @param n partition size
   * @param multiplicity required number of parts equal to the side length
   * @return the count
   */
  public Z sideMultiplicity(final int n, final int multiplicity) {
    if (n == 0) {
      return multiplicity == 0 ? Z.ONE : Z.ZERO;
    }
    bounded(n);
    Z total = Z.ZERO;
    for (int k = 1; (long) k * k <= n; ++k) {
      // r nonempty rows in the arm leave k-r parts k in the top of the partition.
      for (int r = Math.max(0, k - multiplicity); r <= k; ++r) {
        final long remainder = n - (long) k * k - r - (long) k * (multiplicity - k + r);
        for (int j = 0; j <= remainder; ++j) {
          total = total.add(mBounded[r][j].multiply(mBounded[k - 1][(int) remainder - j]));
        }
      }
    }
    return total;
  }
}
