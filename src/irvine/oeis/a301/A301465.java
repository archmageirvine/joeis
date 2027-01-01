package irvine.oeis.a301;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A301465 G.f.: Sum_{n&gt;=0} ( (1+x)^n + (1+2*x)^n )^n * x^n.
 * @author Gregory Morse
 */
public class A301465 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      final Series<Z> g = RING.add(RING.pow(RING.onePlusXToTheN(1), k), RING.pow(RING.onePlusXToTheN(Z.TWO, 1), k));
      sum = sum.add(RING.pow(g, k).coeff(mN - k));
    }
    return sum;
  }
}
