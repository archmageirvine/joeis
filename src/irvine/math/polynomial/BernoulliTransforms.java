package irvine.math.polynomial;

import java.util.ArrayList;
import java.util.List;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;

/**
 * Cached rational arrays associated with Bernoulli numbers.
 * @author Gregory Morse
 */
public final class BernoulliTransforms {
  private final int mScale;
  private final List<Q> mQuarter = new ArrayList<>(List.of(Q.ONE));
  private final MemoryFunctionInt2<Q> mGeneralized = new MemoryFunctionInt2<>() {
    @Override
    protected Q compute(final int n, final int k) {
      if (n == 0) {
        return Q.ONE;
      }
      if (k == 0) {
        return Q.ZERO;
      }
      if (k == 1) {
        return Functions.BERNOULLI.q(n);
      }
      Q sum = Q.ZERO;
      for (int j = 0; j <= n; ++j) {
        sum = sum.add(mGeneralized.get(n - j, k - 1).multiply(Functions.BERNOULLI.q(j)).multiply(Binomial.binomial(n, j)));
      }
      return sum;
    }
  };
  private final MemoryFunctionInt2<Q> mBell = new MemoryFunctionInt2<>() {
    @Override
    protected Q compute(final int n, final int k) {
      if (k == 0) {
        return n == 0 ? Q.ONE : Q.ZERO;
      }
      Q sum = Q.ZERO;
      for (int j = 0; j <= n - k; ++j) {
        final int index = mScale * j;
        final Q value = index == 1 ? Q.HALF : Functions.BERNOULLI.q(index);
        sum = sum.add(mBell.get(n - j - 1, k - 1).multiply(value).multiply(Binomial.binomial(n - 1, j)));
      }
      return sum;
    }
  };

  /**
   * Choose the index multiplier in the Bell transform.
   * @param scale index multiplier
   */
  public BernoulliTransforms(final int scale) {
    mScale = scale;
  }

  /**
   * Generalized Bernoulli number.
   * @param n degree
   * @param k order
   * @return the number
   */
  public Q generalized(final int n, final int k) {
    return mGeneralized.get(n, k);
  }

  /**
   * Partial Bell polynomial with argument j given by B(scale*(j-1),1).
   * @param n number of labels
   * @param k number of blocks
   * @return the coefficient
   */
  public Q bell(final int n, final int k) {
    return mBell.get(n, k);
  }

  /**
   * Norlund's generalized Bernoulli polynomial of degree 2n at one quarter.
   * @param n half the degree
   * @return the value
   */
  public Q quarter(final int n) {
    while (mQuarter.size() <= n) {
      final int j = mQuarter.size();
      Q sum = Q.ZERO;
      for (int k = 1; k <= j; ++k) {
        sum = sum.add(mQuarter.get(j - k).multiply(Functions.BERNOULLI.q(2L * k)).multiply(Binomial.binomial(2L * j, 2L * k)));
      }
      mQuarter.add(sum.divide(-4L * j));
    }
    return mQuarter.get(n);
  }
}
