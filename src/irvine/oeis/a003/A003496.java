package irvine.oeis.a003;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002896;

/**
 * A003496 High temperature series for spherical model internal energy on 3-dimensional simple cubic lattice.
 * @author Gregory Morse
 */
public class A003496 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final Series<Q> mWalks = RING.substitute(Series.create(new A002896()), 2);
  // If t = x C(x) for the return series C, the energy series is C(x(t)).
  private final Series<Q> mEnergy = RING.substitute(mWalks, RING.reversion(RING.shift(mWalks, 1)));
  private long mN = -2;

  @Override
  public Z next() {
    mN += 2;
    return mEnergy.coeff(mN).toZ();
  }
}
