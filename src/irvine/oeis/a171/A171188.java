package irvine.oeis.a171;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A171188 G.f. satisfies: AGM(1,A(x)) = 1 + 4*x.
 * @author Gregory Morse
 */
public class A171188 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ONE, new Q(8)));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= mA.size()) {
      final Series<Q> f = RING.create(mA);
      Series<Q> a = RING.one();
      Series<Q> b = f;
      // The order of a-b at least doubles at every AGM step.
      for (long k = 1; k <= mN; k *= 2) {
        final Series<Q> g = RING.divide(RING.add(a, b), Q.TWO);
        b = RING.sqrt(RING.multiply(a, b));
        a = RING.cache(g);
      }
      final Q c = a.coeff(mN).multiply(-2);
      mA.add(c);
    }
    return mA.get(mN).toZ();
  }
}
