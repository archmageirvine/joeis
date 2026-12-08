package irvine.oeis;

import java.util.Arrays;

import irvine.factor.prime.Prime;
import irvine.factor.prime.TrialDivision;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts bounded matrices of fixed width with prescribed uniform margins.
 * @author Gregory Morse
 */
public class FixedWidthMarginMatrix extends AbstractSequence {

  private static final long PRIME_LIMIT = 1L << 29;
  private static final Prime PRIME = new TrialDivision();

  private final int mWidth;
  private final int mCap;
  private final int mRows;
  private final int mDegree;
  private final int mMargin;
  private final int mBlockSize;
  private final Z mBound;
  private int mN;
  private int mLast;
  private Z[] mBlock;

  /**
   * Construct the counts of bounded labelled matrices with equal fixed margins.
   * @param offset sequence offset
   * @param width number of columns
   * @param cap maximum entry
   * @param rows number of rows per unit increase in the index
   * @param degree sum of each row
   * @param margin sum of each column per unit increase in the index
   */
  protected FixedWidthMarginMatrix(final int offset, final int width, final int cap, final int rows, final int degree, final int margin) {
    super(offset);
    final long maximum = (long) width * cap;
    if (offset < 0 || width < 2 || cap < 0 || rows < 1 || degree < 0 || degree > maximum
      || (long) rows * degree != (long) width * margin) {
      throw new IllegalArgumentException();
    }
    final boolean complement = 2L * degree > maximum;
    mWidth = width;
    mDegree = complement ? Math.toIntExact(maximum - degree) : degree;
    mCap = Math.min(cap, mDegree);
    mRows = rows;
    mMargin = complement ? Math.toIntExact((long) rows * cap - margin) : margin;
    // At larger widths the grid grows rapidly even across a short block.
    mBlockSize = width <= 5 ? 20 : Math.max(2, 30 / (width - 3));
    mBound = Binomial.binomial((long) width + mDegree - 1, mDegree);
    mN = offset - 1;
    mLast = mN;
  }

  @Override
  public Z next() {
    if (++mN == 0 || mDegree == 0) {
      return Z.ONE;
    }
    if (mN > mLast) {
      mLast = Math.addExact(mN, mBlockSize - 1);
      mBlock = block(mN, mLast);
    }
    return mBlock[mBlockSize - 1 - (mLast - mN)];
  }

  private Z[] block(final int from, final int to) {
    final int order = Math.addExact(Math.multiplyExact(mMargin, to), 1);
    final Z normal = Z.valueOf(order).pow(mWidth - 1);
    final Z bound = mBound.pow((long) mRows * to);
    final Z[] counts = new Z[to - from + 1];
    Arrays.fill(counts, Z.ZERO);
    Z product = Z.ONE;
    for (long k = (PRIME_LIMIT - 1) / order; product.compareTo(bound) <= 0; --k) {
      if (k == 0) {
        throw new ArithmeticException("Insufficient Fourier moduli");
      }
      final long p = k * order + 1;
      if (PRIME.isPrime(p)) {
        final Z prime = Z.valueOf(p);
        final Mod mod = new Mod(p);
        final Fourier grid = new Fourier(mod, order, mod.root(order, k), from, counts.length, normal);
        grid.search(1, 0, order, order, 0);
        final long inverseNormal = normal.modInverse(prime).longValueExact();
        final long inverseProduct = product.modInverse(prime).longValueExact();
        for (int j = 0; j < counts.length; ++j) {
          final long residue = mod.multiply(mod.reduce(grid.mSums[j]), inverseNormal);
          final long digit = mod.multiply(mod.subtract(residue, counts[j].mod(p)), inverseProduct);
          counts[j] = counts[j].add(product.multiply(digit));
        }
        product = product.multiply(p);
      }
    }
    return counts;
  }

  /**
   * Count bounded labelled matrices with given uniform row and column sums.
   * @param height number of rows
   * @param width number of columns
   * @param rowSum sum in each row
   * @param colSum sum in each column
   * @param cap largest entry
   * @return the number of matrices
   */
  public static Z count(final int height, final int width, final int rowSum, final int colSum, final int cap) {
    if (height <= 1 || width <= 1 || rowSum <= 1 || colSum <= 1 || (long) height * rowSum != (long) width * colSum
      || (long) width * cap <= rowSum || (long) height * cap <= colSum) {
      return UniformMarginMatrix.count(height, width, rowSum, colSum, cap);
    }
    if (2L * rowSum > (long) width * cap) {
      return count(height, width, Math.toIntExact((long) width * cap - rowSum),
        Math.toIntExact((long) height * cap - colSum), cap);
    }
    // Choose the cheaper histogram orientation rather than always using the
    // smaller margin: the number of columns also affects the search size.
    final Z modes = Binomial.binomial((long) width + colSum, colSum).divide(colSum + 1L);
    final Z transpose = Binomial.binomial((long) height + rowSum, rowSum).divide(rowSum + 1L);
    if (transpose.compareTo(modes) < 0) {
      return count(width, height, colSum, rowSum, cap);
    }
    final int order = Math.addExact(colSum, 1);
    final Z normal = Z.valueOf(order).pow(width - 1);
    final Z bound = Binomial.binomial((long) width + rowSum - 1, rowSum).pow(height);
    Z result = Z.ZERO;
    Z product = Z.ONE;
    for (long k = (PRIME_LIMIT - 1) / order; product.compareTo(bound) <= 0; --k) {
      if (k == 0 || k * order + 1 <= width) {
        return UniformMarginMatrix.count(height, width, rowSum, colSum, cap);
      }
      final long p = k * order + 1;
      if (PRIME.isPrime(p)) {
        final Z prime = Z.valueOf(p);
        final Mod mod = new Mod(p);
        final RootHistogram histogram = new RootHistogram(mod, mod.root(order, k), height, width, rowSum, colSum, cap);
        histogram.search(0, width, width, 0, histogram.mFactorial[width]);
        final long residue = mod.multiply(histogram.mTotal, normal.modInverse(prime).longValueExact());
        final long digit = mod.multiply(mod.subtract(residue, result.mod(p)), product.modInverse(prime).longValueExact());
        result = result.add(product.multiply(digit));
        product = product.multiply(p);
      }
    }
    return result;
  }

  private static final class Mod {
    private final long mP;
    private final long mReciprocal;

    private Mod(final long p) {
      mP = p;
      mReciprocal = Long.divideUnsigned(-1L, p);
    }

    private long reduce(final long a) {
      // The high product underestimates floor(a/p) by at most one.
      final long r = a - Math.multiplyHigh(a, mReciprocal) * mP;
      return r >= mP ? r - mP : r;
    }

    private long multiply(final long a, final long b) {
      return reduce(a * b);
    }

    private long add(final long a, final long b) {
      final long s = a + b;
      return s >= mP ? s - mP : s;
    }

    private long subtract(final long a, final long b) {
      final long d = a - b;
      return d < 0 ? d + mP : d;
    }

    private long pow(final long a, final long exponent) {
      long result = 1;
      long factor = a;
      for (long e = exponent; e != 0; ) {
        if ((e & 1) != 0) {
          result = multiply(result, factor);
        }
        e >>>= 1;
        if (e != 0) {
          factor = multiply(factor, factor);
        }
      }
      return result;
    }

    private boolean primitive(final long root, final int order) {
      int left = order;
      for (int f = 2; f <= left / f; ++f) {
        if (left % f == 0) {
          if (pow(root, order / f) == 1) {
            return false;
          }
          do {
            left /= f;
          } while (left % f == 0);
        }
      }
      return left == 1 || pow(root, order / left) != 1;
    }

    private long root(final int order, final long cofactor) {
      for (long b = 2; b < mP; ++b) {
        final long root = pow(b, cofactor);
        if (primitive(root, order)) {
          return root;
        }
      }
      throw new ArithmeticException("No primitive root of the required order");
    }
  }

  private static final class RootHistogram {
    private final Mod mMod;
    private final int mOrder;
    private final int mRows;
    private final int mWidth;
    private final int mDegree;
    private final long[] mFactorial;
    private final long[] mInverseFactorial;
    private final long[] mInverse;
    private final int[] mCounts;
    private final long[] mPowers;
    private final long[][][] mFactor;
    private final long[][] mPartial;
    private long mTotal = 0;

    private RootHistogram(final Mod mod, final long root, final int height, final int width,
                          final int rowSum, final int colSum, final int cap) {
      mMod = mod;
      mRows = height;
      mWidth = width;
      mDegree = rowSum;
      mOrder = colSum + 1;
      mPowers = new long[mOrder];
      mPowers[0] = 1;
      mInverse = new long[mOrder + 1];
      mInverse[1] = 1;
      for (int j = 1; j < mOrder; ++j) {
        mPowers[j] = mod.multiply(mPowers[j - 1], root);
        mInverse[j + 1] = mod.pow(j + 1L, mod.mP - 2);
      }
      mFactorial = new long[width + 1];
      mInverseFactorial = new long[width + 1];
      mFactorial[0] = 1;
      for (int j = 1; j <= width; ++j) {
        mFactorial[j] = mod.multiply(mFactorial[j - 1], j);
      }
      mInverseFactorial[width] = mod.pow(mFactorial[width], mod.mP - 2);
      for (int j = width; j > 0; --j) {
        mInverseFactorial[j - 1] = mod.multiply(mInverseFactorial[j], j);
      }
      final long[][] base = new long[width + 1][rowSum + 1];
      base[0][0] = 1;
      for (int m = 1; m <= width; ++m) {
        base[m][0] = 1;
        for (int d = 1; d <= rowSum; ++d) {
          final long v = mod.add(base[m][d - 1], base[m - 1][d]);
          base[m][d] = d <= cap ? v : mod.subtract(v, base[m - 1][d - cap - 1]);
        }
      }
      mFactor = new long[mOrder][width + 1][rowSum + 1];
      for (int j = 0; j < mOrder; ++j) {
        for (int m = 0; m <= width; ++m) {
          for (int d = 0; d <= rowSum; ++d) {
            mFactor[j][m][d] = mod.multiply(base[m][d], mPowers[(int) ((long) j * d % mOrder)]);
          }
        }
      }
      mCounts = new int[mOrder];
      mPartial = new long[mOrder][rowSum + 1];
      mPartial[0][0] = 1;
    }

    private int stabilizer() {
      int period = 1;
      for (int j = 1; j < mOrder; ++j) {
        if (mCounts[j] == mCounts[0]) {
          int a = 1;
          int b = (j + 1) % mOrder;
          while (a < mOrder && mCounts[a] == mCounts[b]) {
            ++a;
            if (++b == mOrder) {
              b = 0;
            }
          }
          if (a == mOrder) {
            ++period;
          } else if (mCounts[a] < mCounts[b]) {
            return 0;
          }
        }
      }
      return period;
    }

    private long coefficient(final long[] prior, final long[] factor, final int degree) {
      long s = 0;
      for (int j = 0; j <= degree; ++j) {
        s = mMod.add(s, mMod.multiply(prior[degree - j], factor[j]));
      }
      return s;
    }

    private void search(final int j, final int left, final int maximum, final long phase, final long weight) {
      if (j + 1 == mOrder) {
        mCounts[j] = left;
        final int stab = stabilizer();
        if (stab != 0) {
          final long row = coefficient(mPartial[j], mFactor[j][left], mDegree);
          final long term = mMod.multiply(mMod.pow(row, mRows), mPowers[(int) ((phase + (long) j * left) % mOrder)]);
          final long multiplicity = mMod.multiply(weight, mMod.multiply(mInverseFactorial[left], mInverse[stab]));
          mTotal = mMod.add(mTotal, mMod.multiply(term, multiplicity));
        }
        return;
      }
      final int low = j == 0 ? 1 + (mWidth - 1) / mOrder
        : (int) Math.max(0, left - (long) (mOrder - j - 1) * maximum);
      final long[] prior = mPartial[j];
      final long[] next = mPartial[j + 1];
      for (int m = low; m <= Math.min(maximum, left); ++m) {
        mCounts[j] = m;
        final long[] factor = mFactor[j][m];
        if (m == 0) {
          System.arraycopy(prior, 0, next, 0, mDegree + 1);
        } else {
          for (int d = 0; d <= mDegree; ++d) {
            next[d] = coefficient(prior, factor, d);
          }
        }
        search(j + 1, left - m, j == 0 ? m : maximum, phase + (long) j * m,
          mMod.multiply(weight, mInverseFactorial[m]));
      }
    }
  }

  private final class Fourier {
    private final Mod mMod;
    private final int mOrder;
    private final int mFrom;
    private final boolean mLazy;
    private final long[] mSums;
    private final long[] mFactors;
    private final int[] mGaps;
    private final long[][] mPowers;
    private final long[][] mPartial;
    private final long[] mPhase;

    private Fourier(final Mod mod, final int order, final long root, final int from, final int count, final Z normal) {
      mMod = mod;
      mOrder = order;
      mFrom = from;
      mLazy = normal.compareTo(Z.valueOf(Long.MAX_VALUE / mod.mP)) <= 0;
      mSums = new long[count];
      mFactors = new long[mWidth + 1];
      mFactors[0] = 1;
      for (int j = 1; j <= mWidth; ++j) {
        mFactors[j] = Math.multiplyExact(mFactors[j - 1], j);
      }
      mGaps = new int[mWidth];
      mPartial = new long[mWidth - 1][mDegree + 1];
      Arrays.fill(mPartial[0], 0, mCap + 1, 1);
      mPowers = new long[order + 1][mCap + 2];
      mPhase = new long[order];
      final long phase = mod.pow(root, order - mMargin);
      long point = 1;
      long twist = 1;
      for (int j = 0; j <= order; ++j) {
        mPowers[j][0] = 1;
        for (int e = 1; e <= mCap + 1; ++e) {
          mPowers[j][e] = mod.multiply(mPowers[j][e - 1], point);
        }
        point = mod.multiply(point, root);
        if (j < order) {
          mPhase[j] = twist;
          twist = mod.multiply(twist, phase);
        }
      }
    }

    private void extend(final int depth, final long[] powers) {
      final long[] previous = mPartial[depth - 1];
      final long[] next = mPartial[depth];
      next[0] = 1;
      // Multiply by a bounded geometric series using its linear denominator.
      for (int j = 1; j <= mDegree; ++j) {
        final long v = mMod.add(previous[j], mMod.multiply(powers[1], next[j - 1]));
        next[j] = j <= mCap ? v : mMod.subtract(v, mMod.multiply(powers[mCap + 1], previous[j - mCap - 1]));
      }
    }

    private long weight() {
      int stabilizer = 1;
      // The first gap is maximal. Only rotations starting at a tie can
      // supersede it or contribute to the translation stabilizer.
      for (int j = 1; j < mWidth; ++j) {
        if (mGaps[j] == mGaps[0]) {
          int a = 1;
          int b = j + 1 == mWidth ? 0 : j + 1;
          while (a < mWidth && mGaps[a] == mGaps[b]) {
            ++a;
            if (++b == mWidth) {
              b = 0;
            }
          }
          if (a == mWidth) {
            ++stabilizer;
          } else if (mGaps[a] < mGaps[b]) {
            return 0;
          }
        }
      }
      long divisor = stabilizer;
      int multiplicity = 1;
      for (int j = 1; j < mWidth; ++j) {
        if (mGaps[j] == 0) {
          ++multiplicity;
        } else {
          divisor *= mFactors[multiplicity];
          multiplicity = 1;
        }
      }
      return mFactors[mWidth] / (divisor * mFactors[multiplicity]);
    }

    private void accumulate(final int depth, final int point, final long phaseIndex, final long weight) {
      final long[] partial = mPartial[depth - 1];
      final long[] powers = mPowers[point];
      long row = 0;
      for (int j = 0; j <= mCap; ++j) {
        row = mMod.add(row, mMod.multiply(partial[mDegree - j], powers[j]));
      }
      final long value = mMod.multiply(mRows == 1 ? row : mMod.pow(row, mRows), mPhase[(int) (phaseIndex % mOrder)]);
      long v = mMod.multiply(weight % mMod.mP, mMod.pow(value, mFrom));
      for (int j = 0; j < mSums.length; ++j) {
        mSums[j] = mLazy ? mSums[j] + v : mMod.add(mSums[j], v);
        v = mMod.multiply(v, value);
      }
    }

    private void search(final int depth, final int point, final int remaining, final int largest, final long phaseIndex) {
      final int low = depth == 1 ? 1 + (mOrder - 1) / mWidth
        : (int) Math.max(0, remaining - (long) (mWidth - depth) * largest);
      for (int gap = low; gap <= Math.min(largest, remaining); ++gap) {
        mGaps[depth - 1] = gap;
        final int next = point + gap;
        final int left = remaining - gap;
        if (depth + 1 == mWidth) {
          mGaps[depth] = left;
          final long multiplicity = weight();
          if (multiplicity != 0) {
            accumulate(depth, next, phaseIndex + next, multiplicity);
          }
        } else {
          extend(depth, mPowers[next]);
          search(depth + 1, next, left, depth == 1 ? gap : largest, phaseIndex + next);
        }
      }
    }
  }
}
