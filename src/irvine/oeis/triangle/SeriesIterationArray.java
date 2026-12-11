package irvine.oeis.triangle;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.Sequence;

/**
 * Coefficients of successive compositional iterates of a zero-constant series.
 * @author Gregory Morse
 */
public class SeriesIterationArray extends UpperLeftTriangle {

  private final MemoryFunctionInt2<Z> mIterates;

  /**
   * Construct the array with column k giving coefficients of the k-th iterate.
   * @param sequence coefficients of the inner series, including its zero constant term
   */
  protected SeriesIterationArray(final Sequence sequence) {
    super(1, 1, 0, -1);
    final PowerSeriesArray powers = new PowerSeriesArray(sequence);
    mIterates = new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (k == 0) {
          return n == 1 ? Z.ONE : Z.ZERO;
        }
        Z sum = Z.ZERO;
        for (int j = 1; j <= n; ++j) {
          final Z prev = get(j, k - 1);
          if (!prev.isZero()) {
            sum = sum.add(prev.multiply(powers.matrixElement(n, j)));
          }
        }
        return sum;
      }
    };
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mIterates.get(n, k);
  }
}
