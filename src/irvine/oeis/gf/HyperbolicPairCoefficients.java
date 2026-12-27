package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Coefficients of (cosh(x) cosh(y) + sinh(x) + sinh(y)) / (1 - sinh(x) sinh(y)).
 * @author Gregory Morse
 */
public class HyperbolicPairCoefficients extends AbstractSequence {

  /** Projection of the bivariate exponential series. */
  protected enum Mode {
    ARRAY, EVEN, ODD, DIAGONAL, ADJACENT, SUM
  }

  private final Mode mMode;
  private final ArrayList<Z[]> mSinh = new ArrayList<>();
  private final ArrayList<Z[]> mCoshSinh = new ArrayList<>();
  private int mN = 0;
  private int mK = -1;

  /**
   * Choose the projection of the coefficient array.
   * @param offset sequence offset
   * @param mode coefficient selection
   */
  protected HyperbolicPairCoefficients(final int offset, final Mode mode) {
    super(offset);
    mMode = mode;
    mN = mode == Mode.ODD ? 1 : 0;
    mSinh.add(new Z[] {Z.ONE});
    mSinh.add(new Z[] {Z.ZERO, Z.ONE});
  }

  private void advance() {
    final int n = mSinh.size();
    final Z[] old = mSinh.get(n - 2);
    final Z[] row = new Z[n + 1];
    Arrays.fill(row, Z.ZERO);
    // (sinh(x)^k)'' = k^2 sinh(x)^k + k(k-1) sinh(x)^(k-2).
    for (int k = n & 1; k <= n; k += 2) {
      if (k < old.length) {
        row[k] = old[k].multiply((long) k * k);
      }
      if (k >= 2) {
        row[k] = row[k].add(old[k - 2].multiply((long) k * (k - 1)));
      }
    }
    mSinh.add(row);
  }

  private Z[] sinh(final int n) {
    while (mSinh.size() <= n) {
      advance();
    }
    return mSinh.get(n);
  }

  private Z[] coshSinh(final int n) {
    while (mCoshSinh.size() <= n) {
      final int k = mCoshSinh.size();
      final Z[] s = sinh(k + 1);
      final Z[] row = new Z[k + 1];
      for (int j = 0; j <= k; ++j) {
        row[j] = s[j + 1].divide(j + 1);
      }
      mCoshSinh.add(row);
    }
    return mCoshSinh.get(n);
  }

  private Z coefficient(final int a, final int b) {
    Z result = Z.ZERO;
    final int n = Math.min(a, b);
    if (((a + b) & 1) == 0) {
      final Z[] x = coshSinh(a);
      final Z[] y = coshSinh(b);
      for (int k = n & 1; k <= n; k += 2) {
        result = result.add(x[k].multiply(y[k]));
      }
    } else {
      final Z[] x = sinh(a);
      final Z[] y = sinh(b);
      for (int k = 0; k <= n; ++k) {
        if (k < a) {
          result = result.add(x[k + 1].multiply(y[k]));
        }
        if (k < b) {
          result = result.add(x[k].multiply(y[k + 1]));
        }
      }
    }
    return result;
  }

  @Override
  public Z next() {
    switch (mMode) {
      case DIAGONAL:
        final int n = mN++;
        return coefficient(n, n);
      case ADJACENT:
        final int k = mN++;
        return coefficient(k + 1, k);
      case SUM:
        Z sum = Z.ZERO;
        for (int j = 0; j <= mN; ++j) {
          sum = sum.add(coefficient(mN - j, j));
        }
        ++mN;
        return sum;
      default:
        if (++mK > mN) {
          mN += mMode == Mode.ARRAY ? 1 : 2;
          mK = 0;
        }
        return coefficient(mN - mK, mK);
    }
  }
}
