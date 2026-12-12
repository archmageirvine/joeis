package irvine.oeis.triangle;

import java.util.function.IntFunction;
import java.util.function.LongFunction;

import irvine.math.MemoryFunction1;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * An array whose columns are exponential generating functions.
 * @author Gregory Morse
 */
public class ExponentialSeriesArray extends UpperLeftTriangle {

  protected static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final MemoryFunction1<Series<Q>> mColumns;

  /**
   * Construct the array with separate bounds on the two matrix indices.
   * @param offset sequence offset
   * @param row0 first row
   * @param col0 first column
   * @param column the exponential generating function as a function of its column
   */
  protected ExponentialSeriesArray(final int offset, final int row0, final int col0, final IntFunction<Series<Q>> column) {
    super(offset, row0, col0, -1);
    mColumns = new MemoryFunction1<>() {
      @Override
      protected Series<Q> compute(final int k) {
        return column.apply(k + col0);
      }
    };
  }

  /**
   * Construct the array from an expression with K standing for the column index.
   * @param offset sequence offset
   * @param row0 first row
   * @param col0 first column
   * @param egf exponential generating function
   */
  protected ExponentialSeriesArray(final int offset, final int row0, final int col0, final String egf) {
    this(offset, row0, col0, k -> SeriesParser.parse(egf.replace("K", String.valueOf(k))));
  }

  /**
   * Create a series by specifying its ordinary coefficients.
   * @param coefficient ordinary coefficient function
   * @return the series
   */
  protected static Series<Q> series(final LongFunction<Q> coefficient) {
    return new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return coefficient.apply(n);
      }
    };
  }

  /**
   * Exponentiate the series with the given coefficients.
   * @param coefficient ordinary coefficient function
   * @return the exponential
   */
  protected static Series<Q> exp(final LongFunction<Q> coefficient) {
    return SQ.substitute(RationalSeriesEnum.EXP.s(), series(coefficient));
  }

  /**
   * Take the logarithm of one plus the series with the given coefficients.
   * @param coefficient ordinary coefficient function
   * @return the logarithm
   */
  protected static Series<Q> log1p(final LongFunction<Q> coefficient) {
    return SQ.substitute(RationalSeriesEnum.LOG1P.s(), series(coefficient));
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final Q value = mColumns.get(k - mCol0).coeff(n).multiply(Functions.FACTORIAL.z(n));
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral exponential generating function coefficient");
    }
    return value.toZ();
  }
}
