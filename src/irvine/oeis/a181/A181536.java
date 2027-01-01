package irvine.oeis.a181;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A181536 G.f.: A(x) = x*exp( Sum_{n&gt;=1} A(2^(n^2)*x^n)/n ).
 * @author Gregory Morse
 */
public class A181536 extends Sequence1 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>();

  private final IntFunction<Z> mScale;

  protected A181536(final IntFunction<Z> scale) {
    mScale = scale;
  }

  /** Construct the sequence. */
  public A181536() {
    this(k -> Z.ONE.shiftLeft((long) k * k));
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Q.ZERO);
      mA.add(Q.ONE);
      return Z.ONE;
    }
    final Series<Q> f = RING.create(mA);
    Series<Q> sum = RING.zero();
    for (int k = 1; k < n; ++k) {
      final Series<Q> g = RING.substitute(f, RING.monomial(new Q(mScale.apply(k)), k));
      sum = RING.add(sum, RING.divide(g, new Q(k)));
    }
    final Q c = RationalSeriesEnum.EXP.s(sum).coeff(n - 1);
    mA.add(c);
    return c.toZ();
  }
}
