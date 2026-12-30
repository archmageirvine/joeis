package irvine.oeis.a007;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A007110 Number of connected labeled 2-regular oriented graphs with n nodes.
 * @author Gregory Morse
 */
public class A007110 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final Series<Q> mAll = Series.createEgf(new A007109());
  private final Series<Q> mConnected = RING.integrate(RING.divide(RING.diff(mAll), mAll));
  private int mN = -1;

  @Override
  public Z next() {
    return mConnected.coeff(++mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
