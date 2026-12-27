package irvine.oeis.gf;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients of products of powers of 1 +/- x^k +/- y^k.
 * @author Gregory Morse
 */
public class BivariateBinomialProduct extends Sequence0 {

  /** Dependence of the factor exponent. */
  protected enum Power {
    CONSTANT, FACTOR, INDEX
  }

  /** Degrees of the factors. */
  protected enum Support {
    ALL, ODD, PRIME
  }

  private final int mX;
  private final int mY;
  private final int mExponent;
  private final Power mPower;
  private final Support mSupport;
  private final boolean mDiagonal;
  private final boolean mSymmetric;
  private final Fast mPrime = new Fast();
  private Z[][] mCoefficients = new Z[0][];
  private Z[][] mPendingCoefficients;
  private int mNextFactor;
  private int mN = 0;
  private int mK = -1;

  /**
   * Choose the bivariate product and the coefficient order.
   * @param x sign of x^k
   * @param y sign of y^k
   * @param exponent multiplier of the factor exponent
   * @param power exponent dependence
   * @param support factor degrees
   * @param diagonal whether to take the main diagonal instead of antidiagonals
   */
  protected BivariateBinomialProduct(final int x, final int y, final int exponent, final Power power,
                                     final Support support, final boolean diagonal) {
    mX = x;
    mY = y;
    mExponent = exponent;
    mPower = power;
    mSupport = support;
    mDiagonal = diagonal;
    mSymmetric = x == y;
  }

  private Z[][] allocate(final int bound) {
    final Z[][] result = new Z[bound + 1][];
    for (int i = 0; i <= bound; ++i) {
      result[i] = new Z[mSymmetric ? i + 1 : bound + 1];
      Arrays.fill(result[i], Z.ZERO);
    }
    return result;
  }

  private Z get(final Z[][] a, final int i, final int j) {
    return mSymmetric && i < j ? a[j][i] : a[i][j];
  }

  private Z update(final Z[][] a, final int i, final int j, final int d, final boolean inverse) {
    Z result = a[i][j];
    if (i >= d) {
      final Z value = get(a, i - d, j);
      result = inverse == (mX < 0) ? result.add(value) : result.subtract(value);
    }
    if (j >= d) {
      final Z value = a[i][j - d];
      result = inverse == (mY < 0) ? result.add(value) : result.subtract(value);
    }
    return result;
  }

  private void applyLinear(final Z[][] a, final int d, final boolean inverse) {
    if (inverse) {
      for (int i = 0; i < a.length; ++i) {
        for (int j = i < d ? d : 0; j < a[i].length; ++j) {
          a[i][j] = update(a, i, j, d, true);
        }
      }
    } else {
      for (int i = a.length - 1; i >= 0; --i) {
        for (int j = a[i].length - 1; j >= (i < d ? d : 0); --j) {
          a[i][j] = update(a, i, j, d, false);
        }
      }
    }
  }

  private Z[][] applySparse(final Z[][] a, final int d, final int exponent) {
    final int bound = a.length - 1;
    final Z[][] result = allocate(bound);
    for (int r = 0; r <= bound / d; ++r) {
      for (int s = 0; s <= bound / d; ++s) {
        final int k = r + s;
        if (exponent > 0 && k > exponent) {
          break;
        }
        Z coefficient = Binomial.binomial(exponent > 0 ? exponent : k - (long) exponent - 1, k)
          .multiply(Binomial.binomial(k, r));
        if (((exponent < 0 ? k : 0) + (mX < 0 ? r : 0) + (mY < 0 ? s : 0) & 1) != 0) {
          coefficient = coefficient.negate();
        }
        final int dx = r * d;
        final int dy = s * d;
        for (int i = dx; i <= bound; ++i) {
          for (int j = dy; j < result[i].length; ++j) {
            final Z value = get(a, i - dx, j - dy);
            if (!value.isZero()) {
              result[i][j] = result[i][j].add(coefficient.multiply(value));
            }
          }
        }
      }
    }
    return result;
  }

  private Z[][] applyFactor(final Z[][] a, final int d, final int index) {
    if ((mSupport == Support.ODD && (d & 1) == 0) || (mSupport == Support.PRIME && !mPrime.isPrime(d))) {
      return a;
    }
    final int exponent = mExponent * (mPower == Power.CONSTANT ? 1 : mPower == Power.FACTOR ? d : index);
    final int length = (a.length - 1) / d + 1;
    if (Math.abs(exponent) > 3 && Math.abs(exponent) > (long) length * length / 3) {
      return applySparse(a, d, exponent);
    }
    for (int j = 0; j < Math.abs(exponent); ++j) {
      applyLinear(a, d, exponent < 0);
    }
    return a;
  }

  private Z[][] unit(final int bound) {
    final Z[][] result = allocate(bound);
    result[0][0] = Z.ONE;
    return result;
  }

  private int extent(final int n) {
    return n + Math.max(12, n / 4);
  }

  private void rebuild(final int bound, final int index) {
    Z[][] result = unit(bound);
    for (int d = bound; d > 0; --d) {
      result = applyFactor(result, d, index);
    }
    mCoefficients = result;
  }

  private void prepareDiagonal(final int n) {
    if (n >= mCoefficients.length) {
      if (mPendingCoefficients != null && mNextFactor == 0) {
        mCoefficients = mPendingCoefficients;
        mPendingCoefficients = null;
      } else {
        rebuild(extent(n), n);
      }
    }
    // Keep serving the current complete block while growing the next one.
    // A block of higher powers has a larger update cost than a linear factor.
    final int end = mCoefficients.length - 1;
    if (mPower == Power.CONSTANT && Math.abs(mExponent) > 1 && end >= 32 && n >= end - end / 8) {
      if (mPendingCoefficients == null) {
        final int bound = extent(end + 1);
        mPendingCoefficients = unit(bound);
        mNextFactor = bound;
      }
      final int steps = (mNextFactor + end - n) / (end - n + 1);
      for (int j = 0; j < steps; ++j) {
        mPendingCoefficients = applyFactor(mPendingCoefficients, mNextFactor--, n);
      }
    }
  }

  @Override
  public Z next() {
    if (mDiagonal) {
      final int n = mN++;
      if (mPower == Power.INDEX) {
        rebuild(n, n);
      } else {
        prepareDiagonal(n);
      }
      return mCoefficients[n][n];
    }
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    if (mN >= mCoefficients.length) {
      rebuild(extent(mN), mN);
    }
    return get(mCoefficients, mK, mN - mK);
  }
}
