package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Exponential coefficients of self-referential nested exponentials.
 * @author Gregory Morse
 */
public class NestedExponentialFixedPoint extends Sequence0 {
  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mCoefficients = new ArrayList<>();
  private final int mParameter;
  private final boolean mRisingDepth;

  /**
   * Choose the power pattern in the nested exponentials.
   * @param parameter exponent multiplier (rising depth) or first exponent
   * @param risingDepth true for increasing powers of x
   */
  protected NestedExponentialFixedPoint(final int parameter, final boolean risingDepth) {
    mParameter = parameter;
    mRisingDepth = risingDepth;
  }

  @Override
  public Z next() {
    final int n = mCoefficients.size();
    if (n == 0) {
      mCoefficients.add(Q.ONE);
      return Z.ONE;
    }
    // Every layer adds at least one degree, so depth n suffices.
    // The unknown nth coefficient of the outer series is not used.
    final Series<Q> a = RING.create(mCoefficients);
    Series<Q> value = RING.one();
    for (int j = n - 1; j >= 0; --j) {
      final int shift = mRisingDepth ? j + 1 : 1;
      final long exponent = mRisingDepth ? (j + 1L) * mParameter : j + (long) mParameter;
      value = RationalSeriesEnum.EXP.s(RING.shift(RING.multiply(RING.pow(a, exponent), value), shift));
    }
    final Q coefficient = value.coeff(n);
    mCoefficients.add(coefficient);
    return coefficient.multiply(Functions.FACTORIAL.z(n)).toZ();
  }
}
