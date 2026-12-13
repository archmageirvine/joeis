package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Counts bounded integer words whose specified finite differences vanish.
 * @author Gregory Morse
 */
public class PolynomialWordSequence extends AbstractSequence {

  private final int mLength;
  private final int mOrder;
  private final int[][] mBasis;
  private final long[][] mRows;
  private final long[] mWeights;
  private final long mRadiusFactor;
  private int mN = 0;
  private Z[] mCounts = {Z.ONE};

  /**
   * Construct the counts of words in 0..n.
   * @param length length of the word
   * @param order order of the finite differences required to vanish
   */
  public PolynomialWordSequence(final int length, final int order) {
    super(1);
    if (order < 2 || order >= length) {
      throw new IllegalArgumentException();
    }
    mLength = length;
    mOrder = order;
    mBasis = new int[length][order - 1];
    for (int i = 0; i < length; ++i) {
      for (int j = 0; j < mBasis[i].length; ++j) {
        mBasis[i][j] = Math.toIntExact(Functions.BINOMIAL.l(i, j + 1));
      }
    }
    if (length == order + 1) {
      mRows = null;
      mWeights = null;
      mRadiusFactor = 0;
      return;
    }

    // Pairwise squared differences give a positive definite form after
    // removing translations. Eliminate low coefficients first and keep
    // its completed squares in exact integral arithmetic.
    final int dim = order - 1;
    final Q[][] gram = new Q[dim][dim];
    for (int j = 0; j < dim; ++j) {
      for (int k = 0; k < dim; ++k) {
        long g = 0;
        for (int a = 1; a < length; ++a) {
          for (int b = 0; b < a; ++b) {
            g += (long) (mBasis[a][j] - mBasis[b][j]) * (mBasis[a][k] - mBasis[b][k]);
          }
        }
        gram[j][k] = new Q(g);
      }
    }
    mRows = new long[dim][dim];
    final Q[] weights = new Q[dim];
    Z scale = Z.ONE;
    for (int j = 0; j < dim; ++j) {
      final Q pivot = gram[j][j];
      final Q[] ratios = new Q[dim];
      Z denominator = Z.ONE;
      for (int k = j; k < dim; ++k) {
        ratios[k] = gram[j][k].divide(pivot);
        denominator = denominator.lcm(ratios[k].den());
      }
      for (int k = j; k < dim; ++k) {
        mRows[j][k] = ratios[k].num().multiply(denominator.divide(ratios[k].den())).longValueExact();
      }
      weights[j] = pivot.divide(denominator.square());
      scale = scale.lcm(weights[j].den());
      for (int k = j + 1; k < dim; ++k) {
        for (int p = j + 1; p < dim; ++p) {
          gram[k][p] = gram[k][p].subtract(gram[k][j].multiply(ratios[p]));
        }
      }
    }
    mWeights = new long[dim];
    for (int i = 0; i < dim; ++i) {
      mWeights[i] = weights[i].num().multiply(scale.divide(weights[i].den())).longValueExact();
    }
    mRadiusFactor = scale.multiply((long) length * length / 4).longValueExact();
  }

  private Z singleDifference(final int n) {
    // Complement the digits with negative binomial coefficients. The
    // required sum is then half the largest possible weighted sum.
    final int target = Z.ONE.shiftLeft(mOrder - 1).multiply(n).intValueExact();
    Z[] ways = new Z[target + 1];
    Arrays.fill(ways, Z.ZERO);
    ways[0] = Z.ONE;
    for (int j = 0; j < mLength; ++j) {
      final int weight = Math.toIntExact(Functions.BINOMIAL.l(mOrder, j));
      final Z[] next = new Z[ways.length];
      final long remove = (n + 1L) * weight;
      for (int s = 0; s <= target; ++s) {
        Z v = ways[s];
        if (s >= weight) {
          v = v.add(next[s - weight]);
        }
        if (s >= remove) {
          v = v.subtract(ways[(int) (s - remove)]);
        }
        next[s] = v;
      }
      ways = next;
    }
    return ways[target];
  }

  private static long ceilDiv(final long x, final long d) {
    return -Math.floorDiv(-x, d);
  }

  private void slopes(long lo, long hi, final long[] values, final boolean oriented, final long[] histogram) {
    final int limit = histogram.length - 1;
    // Intersect all pairwise range constraints for the final slope.
    for (int i = 1; i < mLength; ++i) {
      for (int j = 0; j < i; ++j) {
        final long delta = values[i] - values[j];
        lo = Math.max(lo, ceilDiv(-limit - delta, i - j));
        hi = Math.min(hi, Math.floorDiv(limit - delta, i - j));
        if (lo > hi) {
          return;
        }
      }
    }
    for (long b = lo; b <= hi; ++b) {
      long min = 0;
      long max = 0;
      for (int i = 1; i < mLength; ++i) {
        final long v = values[i] + i * b;
        min = Math.min(min, v);
        max = Math.max(max, v);
      }
      final int range = (int) (max - min);
      // Negating all coefficients preserves the range.
      histogram[range] = Math.addExact(histogram[range], oriented || b != 0 ? 2 : 1);
    }
  }

  private void enumerate(final int i, final long budget, final long[] coefficients, final long[] values,
                         final boolean oriented, final long[] histogram) {
    final long[] row = mRows[i];
    long shift = 0;
    for (int j = i + 1; j < row.length; ++j) {
      shift += row[j] * coefficients[j];
    }
    final long radius = Functions.SQRT.l(budget / mWeights[i]);
    final long lo = Math.max(oriented ? Long.MIN_VALUE : 0, ceilDiv(-radius - shift, row[i]));
    final long hi = Math.floorDiv(radius - shift, row[i]);
    if (i == 0) {
      slopes(lo, hi, values, oriented, histogram);
      return;
    }
    for (long b = lo; b <= hi; ++b) {
      coefficients[i] = b;
      for (int j = 1; j < values.length; ++j) {
        values[j] += b * mBasis[j][i];
      }
      final long q = row[i] * b + shift;
      enumerate(i - 1, budget - mWeights[i] * q * q, coefficients, values, oriented || b != 0, histogram);
      for (int j = 1; j < values.length; ++j) {
        values[j] -= b * mBasis[j][i];
      }
    }
  }

  private void grow(final int limit) {
    final long[] ranges = new long[limit + 1];
    // Among words of range at most R, the sum of squared pairwise
    // differences is at most floor(length^2/4) * R^2, attained at endpoints.
    final long budget = Math.multiplyExact(mRadiusFactor, (long) limit * limit);
    enumerate(mRows.length - 1, budget, new long[mRows.length], new long[mLength], false, ranges);
    mCounts = new Z[ranges.length];
    Z classes = Z.ZERO;
    Z total = Z.ZERO;
    for (int n = 0; n < ranges.length; ++n) {
      classes = classes.add(ranges[n]);
      total = total.add(classes);
      mCounts[n] = total;
    }
  }

  @Override
  public Z next() {
    final int n = ++mN;
    if (mRows == null) {
      return singleDifference(n);
    }
    if (n >= mCounts.length) {
      grow(n + Math.max(4, n / 8));
    }
    return mCounts[n];
  }
}
