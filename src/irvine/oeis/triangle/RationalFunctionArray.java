package irvine.oeis.triangle;

import irvine.math.MemoryFunction1;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.z.Z;

/**
 * An array giving the ordinary coefficients of a rational function in each column.
 * @author Gregory Morse
 */
public class RationalFunctionArray extends UpperLeftTriangle {

  private final MemoryFunction1<Series<Q>> mColumns;

  /**
   * Construct the array with K denoting the column index in the generating function.
   * @param offset sequence offset
   * @param row0 first row
   * @param col0 first column
   * @param function the rational generating function
   */
  protected RationalFunctionArray(final int offset, final int row0, final int col0, final String function) {
    super(offset, row0, col0, -1);
    mColumns = new MemoryFunction1<>() {
      @Override
      protected Series<Q> compute(final int k) {
        return SeriesParser.parse(function.replace("K", String.valueOf(k + col0)));
      }
    };
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final Q value = mColumns.get(k - mCol0).coeff(n);
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral rational generating function coefficient");
    }
    return value.num();
  }
}
