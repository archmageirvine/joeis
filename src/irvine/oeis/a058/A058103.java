package irvine.oeis.a058;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a010.A010815;

/**
 * A058103 McKay-Thompson series of class 10b for Monster.
 * @author Sean A. Irvine
 */
public class A058103 extends AbstractSequence {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final Series<Q> mSeries = gf();
  private int mN = -1;

  // Multiply by x to represent the leading pole at index -1.
  private static Series<Q> gf() {
    final Series<Q> eta = Series.create(new A010815());
    final Series<Q> eta2 = SQ.substitute(eta, 2);
    final Series<Q> eta25 = SQ.substitute(eta, 25);
    final Series<Q> eta50 = SQ.substitute(eta, 50);
    final Series<Q> t = SQ.multiply(SQ.substitute(eta, 5), SQ.substitute(eta, 10));
    final Series<Q> c = SQ.square(SQ.divide(SQ.multiply(eta, eta2), t));
    final Series<Q> r = SQ.subtract(SQ.divide(eta25, eta), SQ.shift(SQ.divide(eta50, eta2), 1));
    final Series<Q> u = SQ.multiply(SQ.shift(SQ.square(r), 2), Q.FIVE);
    final Series<Q> v = SQ.multiply(SQ.shift(SQ.square(SQ.divide(SQ.multiply(eta25, eta50), t)), 6), new Q(25));
    return SQ.add(SQ.add(SQ.monomial(Q.TWO, 1), v), SQ.multiply(c, SQ.add(SQ.one(), u)));
  }

  /** Construct the sequence. */
  public A058103() {
    super(-1);
  }

  @Override
  public Z next() {
    return mSeries.coeff(++mN).toZ();
  }
}
