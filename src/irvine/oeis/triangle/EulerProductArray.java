package irvine.oeis.triangle;

import irvine.math.MemoryFunction1;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * Coefficient arrays with a generalized Euler product in each column.
 * @author Gregory Morse
 */
public class EulerProductArray extends UpperLeftTriangle {

  /** Contribution of a factor at degree j to the logarithmic derivative. */
  @FunctionalInterface
  protected interface Weight {
    /**
     * For a factor (1 - c x^j)^(-e), return e times c^r.
     * @param k column
     * @param j degree of the monomial
     * @param r positive power
     * @return factor weight
     */
    Z weight(int k, long j, long r);
  }

  private final MemoryFunction1<LogDerivativeTransform> mColumns;

  /**
   * Construct the array.
   * @param first first column index
   * @param weight factor weights
   */
  protected EulerProductArray(final int first, final Weight weight) {
    super(0, 0, first, -1);
    mColumns = new MemoryFunction1<>() {
      @Override
      protected LogDerivativeTransform compute(final int k) {
        return new LogDerivativeTransform(new LambdaSequence(1, n -> {
          Z sum = Z.ZERO;
          for (long j = 1; j <= n / j; ++j) {
            if (n % j == 0) {
              final long r = n / j;
              sum = sum.add(weight.weight(k, j, r).multiply(j));
              if (j != r) {
                sum = sum.add(weight.weight(k, r, j).multiply(r));
              }
            }
          }
          return sum;
        }));
      }
    };
  }

  /**
   * Sum the r-th powers from 1 to k for products of linear factors.
   * @param k upper bound
   * @param r exponent
   * @return the power sum
   */
  protected static Z powerSum(final int k, final long r) {
    Z sum = Z.ZERO;
    for (long i = 1; i <= k; ++i) {
      sum = sum.add(Z.valueOf(i).pow(r));
    }
    return sum;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mColumns.get(k).a(n);
  }
}
