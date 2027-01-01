package irvine.oeis.a187;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A187736 G.f. satisfies: A(x) = x*Sum{n&gt;=0} A( n*x/(1+n*x) )^n.
 * @author Gregory Morse
 */
public class A187736 extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO, Z.ONE));
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 2) {
      final Series<Z> f = RING.create(mA);
      Z c = Z.ZERO;
      for (int k = 1; k < mN; ++k) {
        final Series<Z> v = RING.monomial(Z.valueOf(k), 1);
        final Series<Z> g = RING.substitute(f, RING.divide(v, RING.add(RING.one(), v)));
        c = c.add(RING.pow(g, k).coeff(mN - 1));
      }
      mA.add(c);
    }
    return mA.get(mN);
  }
}
