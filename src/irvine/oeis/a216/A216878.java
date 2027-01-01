package irvine.oeis.a216;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A216878 G.f. satisfies: A(x) = 1 / Product_{n&gt;=1} (1 + x^n*A(x)) * (1 + x^n/A(x)) * (1-x^n).
 * @author Gregory Morse
 */
public class A216878 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      Series<Z> g = RING.one();
      final Series<Z> h = RING.inverse(f);
      for (int k = 1; k <= mN; ++k) {
        final Series<Z> t = RING.add(RING.one(), RING.shift(f, k));
        final Series<Z> u = RING.add(RING.one(), RING.shift(h, k));
        g = RING.divide(g, RING.multiply(RING.multiply(t, u), RING.oneMinusXToTheN(k)));
      }
      final Z c = g.coeff(mN);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
