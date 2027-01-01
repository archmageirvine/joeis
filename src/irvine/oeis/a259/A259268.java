package irvine.oeis.a259;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A259268 G.f. satisfies: A(x) = Series_Reversion( x - 3*A(x)*B(x)^2 ), where B'(x) = 2*A(x).
 * @author Gregory Morse
 */
public class A259268 extends Sequence1 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ZERO, Q.ONE));
  private int mN = -3;

  @Override
  public Z next() {
    mN += 4;
    if (mN >= mA.size()) {
      final Series<Q> f = RING.create(mA);
      final Series<Q> b = RING.integrate(RING.multiply(f, Q.TWO));
      final Series<Q> g = RING.multiply(RING.multiply(f, RING.square(b)), Q.THREE);
      final Q c = RING.reversion(RING.subtract(RING.x(), g)).coeff(mN);
      mA.add(Q.ZERO);
      mA.add(Q.ZERO);
      mA.add(Q.ZERO);
      mA.add(c);
    }
    return mA.get(mN).toZ();
  }
}
