package irvine.oeis.a007;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a010.A010815;

/**
 * A007253 McKay-Thompson series of class 5a for Monster.
 * @author Sean A. Irvine
 */
public class A007253 extends AbstractSequence {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final Series<Q> mSeries = gf();
  private int mN = -1;

  // Multiply by x to represent the leading pole at index -1.
  private static Series<Q> gf() {
    final Series<Q> eta = Series.create(new A010815());
    final Series<Q> eta5 = SQ.substitute(eta, 5);
    final Series<Q> eta25 = SQ.substitute(eta, 25);
    final Series<Q> r = SQ.divide(eta, eta25);
    final Series<Q> u = SQ.divide(SQ.monomial(Q.FIVE, 1), r);
    final Series<Q> a = SQ.add(SQ.one(), u);
    final Series<Q> b = SQ.add(SQ.x(), SQ.pow(SQ.divide(eta, eta5), 6));
    final Series<Q> c = SQ.multiply(SQ.subtract(r, SQ.shift(u, 1)), Q.FIVE);
    final Series<Q> d = SQ.divide(SQ.multiply(eta, eta25), SQ.square(eta5));
    return SQ.add(SQ.multiply(a, b), SQ.shift(SQ.multiply(c, SQ.pow(d, 3)), 2));
  }

  protected A007253(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A007253() {
    super(-1);
  }

  @Override
  public Z next() {
    return mSeries.coeff(++mN).toZ();
  }
}
