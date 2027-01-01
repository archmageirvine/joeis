package irvine.oeis.a156;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A156907 G.f.: A(x) = 1 + x*exp( Sum_{k&gt;=1} [A(2^k*x) - 1]^k/k ).
 * @author Gregory Morse
 */
public class A156907 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>();

  private final Z mBase;

  protected A156907(final Z base) {
    mBase = base;
  }

  /** Construct the sequence. */
  public A156907() {
    this(Z.TWO);
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Q.ZERO);
      return Z.ONE;
    }
    final Series<Q> f = RING.create(mA);
    Series<Q> sum = RING.zero();
    for (int k = 1; k < n; ++k) {
      final Series<Q> g = RING.substitute(f, RING.monomial(new Q(mBase.pow(k)), 1));
      sum = RING.add(sum, RING.divide(RING.pow(g, k), new Q(k)));
    }
    final Q c = RationalSeriesEnum.EXP.s(sum).coeff(n - 1);
    mA.add(c);
    return c.toZ();
  }
}
