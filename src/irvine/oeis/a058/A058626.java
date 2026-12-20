package irvine.oeis.a058;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A058626 McKay-Thompson series of class 30e for Monster.
 * @author Sean A. Irvine
 */
public class A058626 extends IntegerGfSequence {

  // Multiply by x to represent the leading pole at index -1.
  private static Series<Q> gf() {
    final Series<Q> t = new A058513().s();
    final Series<Q> t2 = SQ.substitute(t, 2);
    final Series<Q> s = SQ.add(SQ.shift(t, 1), t2);
    final Series<Q> num = SQ.add(SQ.shift(SQ.add(SQ.monomial(Q.TWO, 2), s), 1), SQ.multiply(t, t2));
    return SQ.divide(num, SQ.add(SQ.monomial(Q.FIVE, 2), s));
  }

  /** Construct the sequence. */
  public A058626() {
    super(-1, gf());
  }

  @Override
  protected long coefficientIndex(final long n) {
    return n + 1;
  }
}
