package irvine.oeis.a002;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A002908 High temperature expansion of -u/J in odd powers of v = tanh(J/kT), where u is energy per site of the spin-1/2 Ising model on square lattice with nearest-neighbor interaction J at temperature T.
 * @author Sean A. Irvine
 */
public class A002908 extends Sequence1 {

  protected static final SeriesRing<Q> RING = SeriesRing.SQ;
  // Square-lattice duality: H(x) = 1+x - (1-x) L(x)/2, x = v^2,
  // where L is the low-temperature energy series A002909.
  private final Series<Q> mEnergy = RING.multiply(RING.oneMinusXToTheN(1), Series.create(new A002909()));
  private int mN = 0;

  @Override
  public Z next() {
    final Q h = mEnergy.coeff(++mN).multiply(Q.HALF);
    return (mN == 1 ? Q.ONE.subtract(h) : h.negate()).toZ();
  }
}
