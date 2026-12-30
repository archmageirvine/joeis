package irvine.oeis.a003;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A003279 High temperature series for spherical model susceptibility on 3-dimensional simple cubic lattice.
 * @author Gregory Morse
 */
public class A003279 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final Series<Q> mSusceptibility = RING.inverse(RING.subtract(RING.substitute(Series.create(new A003496()), 2), RING.monomial(new Q(6), 1)));
  private long mN = -1;

  @Override
  public Z next() {
    return mSusceptibility.coeff(++mN).toZ();
  }
}
