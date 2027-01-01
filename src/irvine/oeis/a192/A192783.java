package irvine.oeis.a192;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A192783 G.f. satisfies: A(x) = Product_{n&gt;=1} 1/(1 - x^n*A(x)^(n^3)).
 * @author Gregory Morse
 */
public class A192783 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      Series<Z> g = RING.one();
      for (long k = 1; k <= mN; ++k) {
        final Series<Z> h = RING.shift(RING.pow(f, k * k * k), k);
        g = RING.divide(g, RING.subtract(RING.one(), h));
      }
      final Z c = g.coeff(mN);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
