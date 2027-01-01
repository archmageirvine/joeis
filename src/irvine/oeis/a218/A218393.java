package irvine.oeis.a218;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A218393 E.g.f. A(x) satisfies: Sum_{n&gt;=0} 3^(n^2-n) * x^n/n! / A(3^n*x) = 1.
 * @author Gregory Morse
 */
public class A218393 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= mA.size()) {
      final Series<Q> f = RING.create(mA);
      final Series<Q> g = RING.inverse(f);
      Q c = Q.ZERO;
      for (int k = 0; k <= mN; ++k) {
        final Z power = Z.THREE.pow((long) k * (mN - 1));
        c = c.add(g.coeff(mN - k).multiply(power).divide(Functions.FACTORIAL.z(k)));
      }
      mA.add(c);
    }
    return mA.get(mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
