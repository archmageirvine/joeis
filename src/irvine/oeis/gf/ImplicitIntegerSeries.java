package irvine.oeis.gf;

import java.util.Arrays;

import irvine.math.series.ProxySeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients of an implicitly specified series with a unit derivative.
 * @author Gregory Morse
 */
public class ImplicitIntegerSeries extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final long[] mPrefix;
  private final Series<Z> mTail;
  private int mN = -1;

  /**
   * Expand the unique solution <code>u(x)</code> with <code>u(0)=0</code>
   * and return the indicated prefix followed by the positive-degree coefficients of <code>u</code>.
   * @param coefficients coefficients of the polynomial in <code>u</code>, each in ascending powers of <code>x</code>
   * @param prefix coefficients preceding those of the implicit tail
   */
  protected ImplicitIntegerSeries(final long[][] coefficients, final long... prefix) {
    mPrefix = prefix.clone();
    final long derivative = coefficients[1][0];
    if (coefficients[0][0] != 0 || (derivative != 1 && derivative != -1)) {
      throw new IllegalArgumentException("Expected zero initial value and a unit derivative");
    }
    // Substitute u = x*v, divide by x, and solve for the unshifted
    // linear term. Every occurrence of v on the right is now delayed.
    final ProxySeries<Z> v = new ProxySeries<>();
    Series<Z> rhs = Series.create(Arrays.copyOfRange(coefficients[0], 1, coefficients[0].length));
    Series<Z> power = v;
    for (int j = 1; j < coefficients.length; ++j) {
      final long[] row = coefficients[j];
      if (j == 1) {
        rhs = RING.add(rhs, RING.shift(RING.multiply(Series.create(Arrays.copyOfRange(row, 1, row.length)), power), 1));
      } else {
        power = j == 2 ? RING.square(v) : RING.multiply(power, v);
        rhs = RING.add(rhs, RING.shift(RING.multiply(Series.create(row), power), j - 1));
      }
    }
    mTail = v.set(derivative < 0 ? rhs : RING.negate(rhs));
  }

  @Override
  public Z next() {
    return ++mN < mPrefix.length ? Z.valueOf(mPrefix[mN]) : mTail.coeff(mN - mPrefix.length);
  }
}
