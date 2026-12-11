package irvine.oeis.triangle;

import java.util.function.BiFunction;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * An array whose columns are logarithms of unit-constant EGFs.
 * @author Gregory Morse
 */
public class EgfLogarithmArray extends UpperLeftTriangle {

  private final MemoryFunctionInt2<Z> mCoefficients;

  /**
   * Construct the array with column k giving log(B(x,k)).
   * @param offset sequence offset
   * @param row0 first row
   * @param col0 first column
   * @param source factorial-scaled coefficients of B, starting at degree 1
   */
  protected EgfLogarithmArray(final int offset, final int row0, final int col0, final BiFunction<Integer, Integer, Z> source) {
    super(offset, row0, col0, -1);
    final MemoryFunctionInt2<Z> b = new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        return source.apply(n, k);
      }
    };
    mCoefficients = new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (n == 0) {
          return Z.ZERO;
        }
        // A'(x)*B(x) = B'(x), for A(x) = log(B(x)) and B(0) = 1.
        Z sum = b.get(n, k);
        for (int j = 1; j < n; ++j) {
          final Z aj = get(j, k);
          if (!aj.isZero()) {
            sum = sum.subtract(Binomial.binomial(n - 1, j - 1).multiply(aj).multiply(b.get(n - j, k)));
          }
        }
        return sum;
      }
    };
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mCoefficients.get(n, k);
  }
}
