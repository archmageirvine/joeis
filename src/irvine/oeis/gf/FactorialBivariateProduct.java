package irvine.oeis.gf;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Factorial-scaled diagonal of a product of 1 + (x^k + y^k)/k! or its minus-sign reciprocal.
 * @author Gregory Morse
 */
public class FactorialBivariateProduct extends Sequence0 {

  private final boolean mReciprocal;
  private Z[][] mCoefficients = new Z[0][];
  private int mN = -1;

  /**
   * Choose the factors of the product.
   * @param reciprocal true for 1 / (1 - (x^k + y^k)/k!)
   */
  protected FactorialBivariateProduct(final boolean reciprocal) {
    mReciprocal = reciprocal;
  }

  private Z get(final int i, final int j) {
    return i < j ? mCoefficients[j][i] : mCoefficients[i][j];
  }

  private void updateRow(final int i, final int k, final Z[] choose) {
    for (int j = mReciprocal ? 0 : i; mReciprocal ? j <= i : j >= 0; j += mReciprocal ? 1 : -1) {
      Z v = mCoefficients[i][j];
      if (i >= k) {
        v = v.add(get(i - k, j).multiply(choose[i]));
      }
      if (j >= k) {
        v = v.add(mCoefficients[i][j - k].multiply(choose[j]));
      }
      mCoefficients[i][j] = v;
    }
  }

  private void build(final int bound) {
    mCoefficients = new Z[bound + 1][];
    for (int i = 0; i <= bound; ++i) {
      mCoefficients[i] = new Z[i + 1];
      Arrays.fill(mCoefficients[i], Z.ZERO);
    }
    mCoefficients[0][0] = Z.ONE;
    // Scale each coefficient [x^i y^j] by i! j!, turning 1/k! into a binomial weight.
    for (int k = bound; k > 0; --k) {
      final Z[] choose = new Z[bound + 1];
      for (int i = k; i <= bound; ++i) {
        choose[i] = Binomial.binomial(i, k);
      }
      for (int i = mReciprocal ? k : bound; mReciprocal ? i <= bound : i >= k; i += mReciprocal ? 1 : -1) {
        updateRow(i, k, choose);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCoefficients.length) {
      build(mN + Math.max(8, mN / 4));
    }
    return mCoefficients[mN][mN];
  }
}
