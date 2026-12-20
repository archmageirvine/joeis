package irvine.oeis.a054;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002894;

/**
 * A054474 Number of walks on square lattice that start and end at origin after 2n steps, not touching origin at intermediate stages.
 * @author Sean A. Irvine
 */
public class A054474 extends Sequence0 {

  private final Series<Q> mInverse = SeriesRing.SQ.divide(SeriesRing.SQ.one(), Series.create(new A002894()));
  private int mN = -1;

  @Override
  public Z next() {
    return mInverse.coeff(++mN).abs().toZ();
  }
}
