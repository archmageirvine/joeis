package irvine.oeis.a159;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A159592 G.f.: Sum_{n&gt;=0} a(n)*x^n/2^(n(n-1)/2) = exp( Sum_{n&gt;=1} A(x/2^n)^n*x^n/n ).
 * @author Gregory Morse
 */
public class A159592 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>();

  private final int mBase;
  private final boolean mDivide;

  protected A159592(final int base, final boolean divide) {
    mBase = base;
    mDivide = divide;
  }

  /** Construct the sequence. */
  public A159592() {
    this(2, true);
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Q.ONE);
      return Z.ONE;
    }
    final Series<Q> f = RING.create(mA);
    Series<Q> sum = RING.zero();
    for (int k = 1; k <= n; ++k) {
      final Z b = Z.valueOf(mBase).pow(k);
      final Series<Q> g = RING.substitute(f, RING.monomial(mDivide ? new Q(1, b) : new Q(b), 1));
      sum = RING.add(sum, RING.divide(RING.shift(RING.pow(g, k), k), new Q(k)));
    }
    final Q c = RationalSeriesEnum.EXP.s(sum).coeff(n);
    mA.add(c);
    return mDivide ? c.multiply(Z.valueOf(mBase).pow((long) n * (n - 1) / 2)).toZ() : c.toZ();
  }
}
