package irvine.oeis.a281;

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
 * A281186 E.g.f. satisfies: A(x) = exp( 1/A(x) * Integral A(x)^(8/3) dx ).
 * @author Gregory Morse
 */
public class A281186 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= mA.size()) {
      final Series<Q> f = RING.create(mA);
      final Series<Q> g = RING.integrate(RING.powE(f, new Q(8, 3)));
      final Q c = RationalSeriesEnum.EXP.s(RING.divide(g, f)).coeff(mN);
      mA.add(c);
    }
    return mA.get(mN).multiply(Functions.FACTORIAL.z(mN).multiply(Z.THREE.pow(mN))).toZ();
  }
}
