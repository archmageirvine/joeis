package irvine.oeis.a179;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A179496 E.g.f. satisfies: A(x) = A(x)^2*(1 + x*A(x))/(1+x) - x*A'(x).
 * @author Gregory Morse
 */
public class A179496 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ONE, Q.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= mA.size()) {
      final Series<Q> f = RING.create(mA);
      final Series<Q> g = RING.multiply(RING.square(f), RING.add(RING.one(), RING.shift(f, 1)));
      final Q c = RING.divide(g, RING.onePlusXToTheN(1)).coeff(mN).divide(mN - 1);
      mA.add(c);
    }
    return mA.get(mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
