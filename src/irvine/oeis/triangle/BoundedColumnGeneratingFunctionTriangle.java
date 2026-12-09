package irvine.oeis.triangle;

import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;

/**
 * Coefficients of a bivariate rational generating function with shortened rows.
 * @author Gregory Morse
 */
public class BoundedColumnGeneratingFunctionTriangle extends GeneratingFunctionTriangle {

  private final IntUnaryOperator mLastColumn;

  /**
   * Construct the triangle.
   * @param numerator the numerator in triangular coefficient order
   * @param denominator the denominator in triangular coefficient order
   * @param lastColumn inclusive upper column bound in each row
   */
  protected BoundedColumnGeneratingFunctionTriangle(final long[] numerator, final long[] denominator,
                                                    final IntUnaryOperator lastColumn) {
    super(numerator, denominator);
    mLastColumn = lastColumn;
  }

  @Override
  public Z next() {
    while (mTriY > mLastColumn.applyAsInt(mTriX)) {
      super.next();
    }
    return super.next();
  }
}
