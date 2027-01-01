package irvine.oeis.a222;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A222034 G.f. satisfies: A(x) = Sum_{n&gt;=0} n! * x^n * Product_{k=1..n} A(k*x)/(1 + k*x*A(k*x)).
 * @author Gregory Morse
 */
public class A222034 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      Series<Z> g = RING.one();
      Z c = Z.ZERO;
      for (int k = 1; k <= mN; ++k) {
        final Z t = Z.valueOf(k);
        final Series<Z> a = RING.multiply(RING.substitute(f, RING.monomial(t, 1)), t);
        g = RING.divide(RING.multiply(g, a), RING.add(RING.one(), RING.shift(a, 1)));
        c = c.add(g.coeff(mN - k));
      }
      mA.add(c);
    }
    return mA.get(mN);
  }
}
