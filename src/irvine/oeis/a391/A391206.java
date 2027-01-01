package irvine.oeis.a391;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A391206 E.g.f. A(x) satisfies A(x) = 1/(1 - A(x) * Sum_{i&gt;0} x^i/(i! + A(x)*x^i)).
 * @author Gregory Morse
 */
public class A391206 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= mA.size()) {
      final Series<Q> f = RING.create(mA);
      Series<Q> g = RING.zero();
      for (int k = 1; k <= mN; ++k) {
        final Series<Q> d = RING.add(RING.coerce(Functions.FACTORIAL.z(k)), RING.shift(f, k));
        g = RING.add(g, RING.divide(RING.monomial(k), d));
      }
      final Q c = RING.inverse(RING.subtract(RING.one(), RING.multiply(f, g))).coeff(mN);
      mA.add(c);
    }
    return mA.get(mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
