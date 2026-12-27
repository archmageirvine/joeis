package irvine.oeis.a059;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A059713 Number of multi-directed animals on the square lattice.
 * @author Gregory Morse
 */
public class A059713 extends Sequence1 {

  // After Andrei Zabolotskii
  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private static final Series<Z> Q = RING.reversion(RING.divide(RING.x(), RING.create(Z.ONE, Z.ONE, Z.ONE)));
  private static final Series<Z> A = RING.divide(Q, RING.subtract(RING.one(), Q));
  private Series<Z> mPower = RING.one();
  private Series<Z> mSum = RING.zero();
  private int mN = 0;

  @Override
  public Z next() {
    mPower = RING.multiply(mPower, Q);
    mSum = RING.add(mSum, RING.divide(RING.multiply(mPower, Q), RING.subtract(RING.one(), RING.multiply(mPower, RING.add(RING.one(), Q)))));
    return RING.divide(A, RING.subtract(RING.one(), mSum)).coeff(++mN);
  }
}
