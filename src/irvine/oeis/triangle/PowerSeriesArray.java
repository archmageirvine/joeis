package irvine.oeis.triangle;

import irvine.math.MemoryFunction2;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.memory.MemorySequence;

/**
 * Coefficients of successive powers of an ordinary generating function,
 * read by descending antidiagonals.
 * @author Gregory Morse
 */
public class PowerSeriesArray extends UpperLeftTriangle {

  private final MemorySequence mBase;
  private final MemoryFunction2<Integer, Z> mPowers = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer k) {
      if (k == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      if (k == 1) {
        return mBase.a(n);
      }
      Z sum = Z.ZERO;
      for (int j = 0; j <= n; ++j) {
        sum = sum.add(mBase.a(j).multiply(get(n - j, k - 1)));
      }
      return sum;
    }
  };

  /**
   * Construct the array with column k giving coefficients of the k-th power.
   * @param base sequence of coefficients, beginning with the constant term
   */
  protected PowerSeriesArray(final Sequence base) {
    mBase = MemorySequence.cachedSequence(base);
    hasRAM(true);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mPowers.get(n, k);
  }
}
