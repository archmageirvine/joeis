package irvine.oeis.triangle;

import java.util.function.BiFunction;

import irvine.math.MemoryFunction1;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * An array whose columns are exponentials of zero-constant EGFs.
 * @author Gregory Morse
 */
public class EgfExponentialArray extends UpperLeftTriangle {

  private final MemoryFunction1<EgfExponentialTransform> mColumns;

  /**
   * Construct the array with column k giving exp(B(x,k)).
   * @param offset sequence offset
   * @param row0 first row
   * @param col0 first column
   * @param exponent the factorial-scaled coefficients of B, starting at degree 1
   */
  protected EgfExponentialArray(final int offset, final int row0, final int col0, final BiFunction<Integer, Integer, Z> exponent) {
    super(offset, row0, col0, -1);
    mColumns = new MemoryFunction1<>() {
      @Override
      protected EgfExponentialTransform compute(final int k) {
        return new EgfExponentialTransform(new LambdaSequence(1, n -> exponent.apply(Math.toIntExact(n), k + col0)));
      }
    };
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mColumns.get(k - mCol0).a(n);
  }
}
