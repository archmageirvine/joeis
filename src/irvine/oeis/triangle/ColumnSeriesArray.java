package irvine.oeis.triangle;

import java.util.function.IntFunction;

import irvine.math.MemoryFunction1;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * An array read by descending antidiagonals, with one ordinary generating function per column.
 * @author Gregory Morse
 */
public class ColumnSeriesArray extends UpperLeftTriangle {

  /** Power series over the rationals. */
  protected static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final MemoryFunction1<Series<Q>> mColumns;

  /**
   * Construct the array.
   * @param first index of the first column
   * @param series generating function of the specified column
   */
  protected ColumnSeriesArray(final int first, final IntFunction<Series<Q>> series) {
    super(0, 0, first, -1);
    mColumns = new MemoryFunction1<>() {
      @Override
      protected Series<Q> compute(final int k) {
        return series.apply(k);
      }
    };
  }

  /** Construct <code>1+b*x+c*x^2</code>. */
  protected static Series<Q> quadratic(final long b, final long c) {
    return RING.create(Q.ONE, new Q(b), new Q(c));
  }

  /** Reciprocal square root of <code>1+b*x+c*x^2</code>. */
  protected static Series<Q> inverseRoot(final long b, final long c) {
    return RING.inverse(RING.sqrt(quadratic(b, c)));
  }

  /** Construct <code>2/(1+b*x+sqrt(1+2*b*x+c*x^2))</code>. */
  protected static Series<Q> motzkin(final long b, final long c) {
    return RING.inverse(RING.divide(RING.add(quadratic(b, 0), RING.sqrt(quadratic(2 * b, c))), new Q(2)));
  }

  /** Square root of a quadratic radical or its reciprocal divided by the discriminant. */
  protected static Series<Q> nested(final long b, final long c, final boolean reciprocal) {
    final Series<Q> delta = quadratic(b, c * c);
    final Series<Q> s = RING.divide(RING.add(quadratic(c, 0), RING.sqrt(delta)), new Q(2));
    return RING.sqrt(RING.divide(reciprocal ? RING.inverse(s) : s, delta));
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final Q c = mColumns.get(k).coeff(n);
    if (!c.isInteger()) {
      throw new ArithmeticException("Nonintegral series coefficient");
    }
    return c.num();
  }
}
