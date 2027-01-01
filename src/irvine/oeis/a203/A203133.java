package irvine.oeis.a203;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A203133 G.f. A(x) satisfies: a(n) = [x^(n-1)] A( x/(1-x) )^n / (1-x) for n&gt;0 with a(0)=1 where A(x) = Sum_{n&gt;=0} a(n)*x^n.
 * @author Gregory Morse
 */
public class A203133 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 1) {
      final Series<Z> f = RING.create(mA);
      final Series<Z> d = RING.oneMinusXToTheN(1);
      final Series<Z> g = RING.substitute(f, RING.divide(RING.x(), d));
      final Z c = RING.divide(RING.pow(g, mN), d).coeff(mN - 1);
      mA.add(c);
    }
    return mA.get(mN);
  }
}
