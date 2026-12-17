package irvine.oeis.triangle;

import java.util.function.Function;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Words on a symmetric alphabet with zero sum of a function of consecutive letters.
 * @author Gregory Morse
 */
public class AdjacentPairSumArray extends UpperLeftTriangle {

  /** Pair statistic, with zero excluded except for PRODUCT. */
  protected enum Rule {
    /** Product. */
    PRODUCT,
    /** Product of nonzero letters. */
    NONZERO_PRODUCT,
    /** Quotient rounded down. */
    FLOOR,
    /** Quotient truncated toward zero. */
    TRUNCATE,
    /** Signed remainder. */
    REMAINDER
  }

  private final Rule mRule;
  private final int mMin;

  /**
   * Construct the array.
   * @param rule statistic on consecutive letters
   */
  protected AdjacentPairSumArray(final Rule rule) {
    super(1);
    mRule = rule;
    mMin = rule == Rule.PRODUCT ? 0 : 1;
  }

  private int weight(final int a, final int b, final int sign) {
    switch (mRule) {
      case FLOOR:
        return Math.floorDiv(sign * a, b);
      case TRUNCATE:
        return sign * a / b;
      case REMAINDER:
        return sign * (a % b);
      default:
        return sign * a * b;
    }
  }

  // With the magnitudes fixed, each edge sign can be chosen independently:
  // relative signs for products and quotients, numerator signs for remainders.
  // A zero letter contributes only one choice, and breaks the sign chain.
  private final class Half {
    private final int mBound;
    private final int mRadius;
    private final boolean mReverse;
    private Z[][] mCounts;
    private int mSteps;

    private Half(final int bound, final boolean reverse) {
      mBound = bound;
      mReverse = reverse;
      mRadius = mRule == Rule.PRODUCT || mRule == Rule.NONZERO_PRODUCT ? bound * bound : bound;
      mCounts = new Z[bound + 1][1];
      for (int i = mMin; i <= bound; ++i) {
        mCounts[i][0] = Z.ONE;
      }
    }

    private void extend(final int steps) {
      while (mSteps < steps) {
        final Z[][] next = new Z[mBound + 1][2 * ++mSteps * mRadius + 1];
        for (int i = mMin; i <= mBound; ++i) {
          for (int j = mMin; j <= mBound; ++j) {
            final Z[] source = mCounts[j];
            final Z[] target = next[i];
            for (int sign = 1; sign >= (j == 0 ? 1 : -1); sign -= 2) {
              final int shift = mRadius + (mReverse ? weight(j, i, sign) : weight(i, j, sign));
              for (int t = 0; t < source.length; ++t) {
                if (source[t] != null) {
                  target[t + shift] = target[t + shift] == null ? source[t] : target[t + shift].add(source[t]);
                }
              }
            }
          }
        }
        mCounts = next;
      }
    }
  }

  private Z count(final int n, final Half left, final Half right) {
    final int steps = mRule == Rule.NONZERO_PRODUCT ? n + 1 : n;
    left.extend(steps / 2);
    right.extend(steps - steps / 2);
    Z total = Z.ZERO;
    for (int i = mMin; i <= left.mBound; ++i) {
      final Z[] a = left.mCounts[i];
      final Z[] b = right.mCounts[i];
      Z sum = Z.ZERO;
      for (int j = 0, k = (a.length + b.length) / 2 - 1; j < a.length; ++j, --k) {
        if (a[j] != null && b[k] != null) {
          sum = sum.add(a[j].multiply(b[k]));
        }
      }
      total = total.add(i == 0 ? sum : sum.multiply2());
    }
    return mRule == Rule.REMAINDER ? total.divide(4) : total;
  }

  // For a word of length four, fix the two middle magnitudes a,b.
  // With positive middle letters the ends are bt/g and -a(t+g)/g.
  private Z four(final int k) {
    Z total = Z.ZERO;
    for (int a = 1; a <= k; ++a) {
      for (int b = 1; b <= k; ++b) {
        final int g = Functions.GCD.i(a, b);
        final long u = (long) k * g / b;
        final long v = (long) k * g / a;
        total = total.add(Math.min(u, v - g) + Math.min(u, v + g) + 1 - 2 * mMin);
      }
    }
    // If one or both middle letters vanish, the product of the opposite pair must vanish.
    return total.multiply(4).add(mMin == 0 ? Z.valueOf(2L * k + 1).multiply(6L * k + 1) : Z.ZERO);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if ((mRule == Rule.NONZERO_PRODUCT && n == 2) || (mRule == Rule.PRODUCT && n == 3)) {
      return four(k);
    }
    return count(n, new Half(k, true), new Half(k, false));
  }

  /**
   * Return a column function, retaining both halves for increasing lengths.
   * @param k alphabet bound
   * @return counts by length index
   */
  public Function<Long, Z> fixedBound(final int k) {
    return new Function<>() {
      private Half mLeft = new Half(k, true);
      private Half mRight = new Half(k, false);
      private long mLast;

      @Override
      public Z apply(final Long n) {
        if (n < mLast) {
          mLeft = new Half(k, true);
          mRight = new Half(k, false);
        }
        mLast = n;
        return count(n.intValue(), mLeft, mRight);
      }
    };
  }
}
