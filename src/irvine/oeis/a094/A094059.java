package irvine.oeis.a094;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.z.Binomial;
import irvine.oeis.gf.GfSequence;

/**
 * A094059 Analog of A054474 for walks on a 3-dimensional grid.
 * @author Sean A. Irvine
 */
public class A094059 extends GfSequence {

  /** Construct the sequence. */
  public A094059() {
    super(0, 2, SQ.subtract(SQ.monomial(Q.TWO, 0), SQ.inverse(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        if ((n & 1) == 1) {
          return Q.ZERO;
        }
        return Q.valueOf(Binomial.binomial(n, n / 2).pow(3));
      }
    })));
  }
}
