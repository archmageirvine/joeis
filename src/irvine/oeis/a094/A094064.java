package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A094064 Sequences has the properties shown in the Comments lines.
 * @author Sean A. Irvine
 */
public class A094064 extends GfSequence {

  /** Construct the sequence. */
  public A094064() {
    super(0, SQ.subtract(SQ.divide(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        if (n == 0) {
          return Q.THREE;
        }
        if (n == 1) {
          return Q.ZERO;
        }
        if (n == 2) {
          return Q.FIVE;
        }
        if (Predicates.SQUARE.is(n - 1)) {
          return Q.valueOf(Functions.SQRT.l(n - 1)).multiply(4);
        }
        return Q.ZERO;
      }
    }, SQ.oneMinusXToTheN(1)), SQ.inverse(SQ.square(SQ.oneMinusXToTheN(1)))));
  }
}
