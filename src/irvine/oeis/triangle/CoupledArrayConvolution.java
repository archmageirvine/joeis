package irvine.oeis.triangle;

import java.util.HashMap;
import java.util.Map;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;

/**
 * Two square-array recurrences defined by convolutions of rows and antidiagonals.
 * @author Gregory Morse
 */
public final class CoupledArrayConvolution {
  private final boolean mSymmetric;
  private final MemoryFunctionInt2<Z> mValues = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0 || k == 0) {
        return Z.ONE;
      }
      Z total = Z.ZERO;
      if (mSymmetric) {
        for (int j = 0; j <= k; ++j) {
          total = total.add(element(n - k, j).multiply(antidiagonal(k - j)));
        }
      } else {
        for (int j = 0; j <= n; ++j) {
          total = total.add(get(k - 1, j).multiply(get(k - 1, n - j)));
        }
      }
      return total;
    }
  };
  private final Map<Integer, Z> mSums = new HashMap<>();

  /**
   * Choose the square-array recurrence.
   * @param symmetric true for the symmetric array with antidiagonal weights
   */
  public CoupledArrayConvolution(final boolean symmetric) {
    mSymmetric = symmetric;
  }

  /**
   * Compute an element of the array.
   * @param n row
   * @param k column
   * @return array element
   */
  public Z element(final int n, final int k) {
    return mSymmetric && n < k ? mValues.get(k, n) : mValues.get(n, k);
  }

  /**
   * Sum an antidiagonal.
   * @param n sum of the indexes
   * @return sum of the antidiagonal
   */
  public Z antidiagonal(final int n) {
    final Z cached = mSums.get(n);
    if (cached != null) {
      return cached;
    }
    Z total = Z.ZERO;
    for (int j = 0; j <= n; ++j) {
      total = total.add(element(n - j, j));
    }
    mSums.put(n, total);
    return total;
  }
}
