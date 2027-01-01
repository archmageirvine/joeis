package irvine.oeis.a222;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A222035 G.f.: Sum_{n&gt;=0} Product_{k=1..n} (1 - 1/(1 + k*(k+1)*(k+2)/3!*x)).
 * @author Gregory Morse
 */
public class A222035 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private int mN = -1;

  @Override
  public Z next() {
    Z c = ++mN == 0 ? Z.ONE : Z.ZERO;
    Series<Z> g = RING.one();
    for (int k = 1; k <= mN; ++k) {
      final Z t = Binomial.binomial(k + 2, 3);
      g = RING.divide(RING.multiply(g, t), RING.onePlusXToTheN(t, 1));
      c = c.add(g.coeff(mN - k));
    }
    return c;
  }
}
