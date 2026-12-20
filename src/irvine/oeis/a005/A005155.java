package irvine.oeis.a005;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000312;
import irvine.oeis.gf.EgfSequence;

/**
 * A005155 Number of degree sequences of n-node graphs.
 * @author Sean A. Irvine
 */
public class A005155 extends EgfSequence {

  // After Michael Somos
  private static Series<Q> gf() {
    final Series<Q> a = Series.createEgf((Sequence) new A000312());
    final Series<Q> b = SQ.subtract(SQ.one(), SQ.integrate(a));
    final Series<Q> c = SQ.integrate(SQ.divide(SQ.one(), b));
    final Series<Q> s = SQ.sqrt(SQ.subtract(SQ.multiply(a, Q.TWO), SQ.one()));
    return SQ.multiply(SQ.divide(SQ.add(SQ.one(), SQ.multiply(b, s)), Q.TWO), RationalSeriesEnum.EXP.s(c));
  }

  /** Construct the sequence. */
  public A005155() {
    super(0, gf());
  }
}
