package irvine.oeis.gf;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Sums of successive trigonometric products with arguments x, 2x, 3x, ...
 * @author Gregory Morse
 */
public class TrigonometricProductSums extends Sequence0 {

  /** Type of factor in the product. */
  protected enum Factor {
    SINH, SIN, COSH
  }

  private final Factor mFactor;
  private final boolean mWeighted;
  private final boolean mCompose;
  private final ArrayList<Z[]> mDerivatives = new ArrayList<>();
  private final ArrayList<Z> mTotals = new ArrayList<>();
  private final Z[][] mComposition = {{Z.ONE}, {Z.ONE}};

  /**
   * Choose the product and coefficient convention.
   * @param factor trigonometric factor; COSH includes a factor x
   * @param weighted whether to divide the product of k factors by k!
   * @param compose whether to take ordinary coefficients after substituting arcsin(2x) or arcsinh(2x)
   */
  protected TrigonometricProductSums(final Factor factor, final boolean weighted, final boolean compose) {
    mFactor = factor;
    mWeighted = weighted;
    mCompose = compose;
  }

  private Z compose(final int n) {
    final int parity = n & 1;
    if (n >= 2) {
      final Z[] previous = mComposition[parity];
      final Z[] next = new Z[previous.length + 1];
      final long k = n - 2L;
      final long correction = (mFactor == Factor.SIN ? 1 : -1) * k * k;
      for (int j = 0; j < next.length; ++j) {
        next[j] = j == 0 ? Z.ZERO : previous[j - 1];
        if (j < previous.length) {
          next[j] = next[j].add(previous[j].multiply(correction));
        }
      }
      mComposition[parity] = next;
    }
    // The operator (1 +/- x^2)D^2 +/- xD becomes D^2 in the inverse-function argument.
    final Z[] weights = mComposition[parity];
    Z result = Z.ZERO;
    for (int j = 0; j < weights.length; ++j) {
      if (!weights[j].isZero()) {
        result = result.add(weights[j].multiply(mTotals.get(2 * j + parity)));
      }
    }
    return result.shiftLeft(n).divide(Functions.FACTORIAL.z(n));
  }

  @Override
  public Z next() {
    final int n = mDerivatives.size();
    final Z[] row = new Z[n + 1];
    row[0] = n == 0 ? Z.ONE : Z.ZERO;
    Z total = row[0];
    final boolean cosh = mFactor == Factor.COSH;
    final int degree = cosh ? n - 1 : n;
    final Z[] choose = new Z[degree + 1];
    if (degree >= 0) {
      choose[0] = Z.ONE;
      for (int j = 1; j <= degree; ++j) {
        choose[j] = choose[j - 1].multiply(degree - j + 1).divide(j);
      }
    }
    mDerivatives.add(row);
    for (int k = 1; k <= n; ++k) {
      Z v = Z.ZERO;
      Z power = cosh ? Z.ONE : Z.valueOf(k);
      final long square = (mFactor == Factor.SIN ? -1L : 1L) * k * k;
      for (int j = cosh ? 0 : 1; j <= degree - k + 1; j += 2) {
        final Z term = mDerivatives.get(degree - j)[k - 1];
        if (!term.isZero()) {
          v = v.add(choose[j].multiply(power).multiply(term));
        }
        power = power.multiply(square);
      }
      row[k] = cosh ? v.multiply(n) : v;
      total = total.add(mWeighted ? row[k].divide(Functions.FACTORIAL.z(k)) : row[k]);
    }
    if (mCompose) {
      mTotals.add(total);
      return compose(n);
    }
    return total;
  }
}
