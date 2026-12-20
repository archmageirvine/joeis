package irvine.oeis.a058;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a010.A010815;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A058513 McKay-Thompson series of class 15b for Monster.
 * @author Sean A. Irvine
 */
public class A058513 extends IntegerGfSequence {

  // Multiply by x to represent the leading pole at index -1.
  private static Series<Q> gf() {
    final Series<Q> eta = Series.create(new A010815());
    final Series<Q> eta3 = SQ.substitute(eta, 3);
    final Series<Q> eta5 = SQ.substitute(eta, 5);
    final Series<Q> eta15 = SQ.substitute(eta, 15);
    final Series<Q> a = SQ.divide(eta, SQ.substitute(eta, 25));
    final Series<Q> b = SQ.divide(eta3, SQ.substitute(eta, 75));
    final Series<Q> ta = SQ.add(a, SQ.divide(SQ.monomial(Q.FIVE, 2), a));
    final Series<Q> tb = SQ.add(b, SQ.divide(SQ.monomial(Q.FIVE, 6), b));
    final Series<Q> t = SQ.subtract(SQ.multiply(ta, tb), SQ.monomial(Q.FIVE, 4));
    final Series<Q> u = SQ.divide(SQ.subtract(b, SQ.shift(a, 2)), SQ.square(SQ.multiply(a, b)));
    final Series<Q> w = SQ.pow(SQ.divide(SQ.multiply(eta, eta3), SQ.multiply(eta5, eta15)), 3);
    return SQ.add(SQ.monomial(Q.TWO, 1), SQ.multiply(SQ.multiply(t, u), w));
  }

  /** Construct the sequence. */
  public A058513() {
    super(-1, gf());
  }

  @Override
  protected long coefficientIndex(final long n) {
    return n + 1;
  }
}
