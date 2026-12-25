package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Implicit series defined through coefficientwise absolute values of reciprocal powers.
 * @author Gregory Morse
 */
public class AbsoluteReciprocalSeries extends Sequence0 {
  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mCoefficients = new ArrayList<>();
  private final Series<Z> mTail;
  private int mN = -1;

  /**
   * Choose the placement of the absolute value around the reciprocal.
   * @param power exponent of the reciprocal or its absolute series
   * @param outside true for A=1+x*A*abs(A^(-power)), false for A=1+x*abs(A^(-1))^power
   */
  protected AbsoluteReciprocalSeries(final int power, final boolean outside) {
    mCoefficients.add(Z.ONE);
    final Series<Z> a = new AbstractInfiniteSeries<>() {
      @Override
      public Z coeff(final long n) {
        return n < 0 ? Z.ZERO : mCoefficients.get(Math.toIntExact(n));
      }
    };
    final Series<Z> inverse = RING.pow(a, outside ? -power : -1);
    final Series<Z> abs = new AbstractInfiniteSeries<>() {
      @Override
      public Z coeff(final long n) {
        return inverse.coeff(n).abs();
      }
    };
    mTail = outside ? RING.multiply(a, abs) : RING.pow(abs, power);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z coeff = mTail.coeff(mN - 1);
    mCoefficients.add(coeff);
    return coeff;
  }
}
