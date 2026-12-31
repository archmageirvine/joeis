package irvine.oeis.a403;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A403861 allocated for Ali Jafari.
 * @author Sean A. Irvine
 */
public class A403861 extends GfSequence {

  private static Series<Q> build() {
    final Series<Q> s = SQ.sqrt(SQ.oneMinusXToTheN(Q.FOUR, 1));
    return SQ.divide(SQ.square(SQ.add(SQ.one(), s)), SQ.multiply(SQ.multiply(SQ.multiply(s, SQ.subtract(s, SQ.x())), SQ.subtract(SQ.monomial(Q.THREE, 0), s)), Q.TWO));
  }

  /** Construct the sequence. */
  public A403861() {
    super(0, build());
  }
}
