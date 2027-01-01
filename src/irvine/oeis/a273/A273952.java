package irvine.oeis.a273;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A273952 E.g.f. A(x) satisfies: A( sqrt( A(x^2*exp(-x)) ) ) = x, where A(x) = Sum_{n&gt;=1} a(n)*x^n/(2^(n-1)*(n-1)!).
 * @author Gregory Morse
 */
public class A273952 extends Sequence1 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ZERO, Q.ONE));
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    if (mN >= mA.size()) {
      final Series<Q> f = RING.create(mA);
      final Series<Q> e = RationalSeriesEnum.EXP.s(RING.negate(RING.x()));
      final Series<Q> g = RING.multiply(e, RING.substitute(RING.shift(f, -1), RING.shift(e, 2)));
      final Q c = RING.reversion(RING.shift(RING.sqrt(g), 1)).coeff(mN);
      mA.add(c);
    }
    return mA.get(mN).multiply(Functions.FACTORIAL.z(mN - 1).shiftLeft(mN - 1)).toZ();
  }
}
